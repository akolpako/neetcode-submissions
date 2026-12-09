class Twitter {

    private static int timeCounter = 0;
    private final Map<Integer, List<Tweet>> usersTweets;
    private final Map<Integer, Set<Integer>> followersToFollowees; // 1 follower to n followees

    public Twitter() {
        usersTweets = new HashMap<>();
        followersToFollowees = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId);
        addToUsersTweets(userId, tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<TweetCursor> tweetsCursors = getFollowees(userId)
            .stream()
            .map(followee -> getUserTweets(followee))
            .map(tweets -> new TweetCursor(tweets))
            .collect(Collectors.toCollection(ArrayList::new));
        tweetsCursors.add(new TweetCursor(getUserTweets(userId)));

        TweetsMerger tweetsMerger = new TweetsMerger(tweetsCursors);

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            if(tweetsMerger.isEmpty()) {
                break;
            }
            Tweet nextTweet = tweetsMerger.nextTweet();
            result.add(nextTweet.id);
        }

        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        addToFollowees(followerId, followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        removeFromFollowees(followerId, followeeId);
    }

    private void addToFollowees(int followerId, int followeeId) {
        var followees = getFollowees(followerId);

        followees.add(followeeId);
    }

    private void removeFromFollowees(int followerId, int followeeId) {
        var followees = getFollowees(followerId);

        followees.remove(followeeId);
    }

    private void addToUsersTweets(int userId, Tweet tweet) {
        var tweets = getUserTweets(userId);

        tweets.add(tweet);
    }

    private List<Tweet> getUserTweets(int userId) {
        return usersTweets.computeIfAbsent(userId, i -> new ArrayList<>());
    }

    private Set<Integer> getFollowees(int followerId) {
        return followersToFollowees.computeIfAbsent(followerId, i -> new HashSet<>());
    }

    private static class TweetsMerger {
        private final PriorityQueue<TweetCursor> cursorsQueue;

        private TweetsMerger(Collection<TweetCursor> cursors) {
            this.cursorsQueue = new PriorityQueue<>(TweetCursor.COMPARATOR);
            for (TweetCursor cursor : cursors) {
                if (cursor.hasCurrent()) {
                    this.cursorsQueue.offer(cursor);
                }
            }
        }

        private boolean isEmpty() {
            return cursorsQueue.isEmpty();
        }

        private Tweet nextTweet() {
            TweetCursor latestCursor = cursorsQueue.poll();
            Tweet latestTweet = latestCursor.getCurr();
            latestCursor.moveToNext();

            if (latestCursor.hasCurrent()) {
                cursorsQueue.offer(latestCursor);
            }
            
            return latestTweet;
        }
        
    }

    private static class TweetCursor {
        private static final Comparator<TweetCursor> COMPARATOR = 
            Comparator.comparingInt((TweetCursor c) -> c.getCurr().time).reversed();

        private final List<Tweet> tweets;
        private int i;

        private TweetCursor(List<Tweet> tweets) {
            this.tweets = tweets;
            this.i = tweets.size() - 1;
        }

        private boolean hasCurrent() {
            return i >= 0;
        }

        private void moveToNext() {
            i--;
        }

        private Tweet getCurr() {
            return tweets.get(i);
        }
    }

    private static class Tweet {

        private final int id;
        private final int time;

        private Tweet(int id) {
            this.id = id;
            this.time = timeCounter++;
        }
    }
}
