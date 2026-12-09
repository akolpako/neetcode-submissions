class Twitter {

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
        List<TweetsNav> tweetsNavs = getFollowees(userId)
            .stream()
            .map(followee -> getUserTweets(followee))
            .map(tweets -> new TweetsNav(tweets))
            .collect(Collectors.toCollection(ArrayList::new));
        tweetsNavs.add(new TweetsNav(getUserTweets(userId)));

        TweetsNavOfNav navOfNav = new TweetsNavOfNav(tweetsNavs);

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Tweet nextTweet = navOfNav.nextTweet();
            if (nextTweet == null){
                break;
            } 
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

    private static class TweetsNavOfNav {
        private final PriorityQueue<TweetsNav> navsQueue;

        private TweetsNavOfNav(Collection<TweetsNav> navs) {
            this.navsQueue = new PriorityQueue<>(TweetsNav.COMPARATOR);
            for (TweetsNav n : navs) {
                if (n.hasNotEnded()) {
                    this.navsQueue.offer(n);
                }
            }
        }

        private Tweet nextTweet() {
            if (navsQueue.isEmpty()) {
                return null;
            }

            TweetsNav latestNav = navsQueue.poll();
            Tweet latestTweet = latestNav.getCurr();
            latestNav.moveToNext();

            if (latestNav.hasNotEnded()) {
                navsQueue.offer(latestNav);
            }
            
            return latestTweet;
        }
        
    }

    private static class TweetsNav {
        private static final Comparator<TweetsNav> COMPARATOR = 
            Comparator.comparingInt((TweetsNav n) -> n.getCurr().time).reversed();

        private final List<Tweet> tweets;
        private int i;

        private TweetsNav(List<Tweet> tweets) {
            this.tweets = tweets;
            this.i = tweets.size() - 1;
        }

        private boolean hasNotEnded() {
            return i >= 0;
        }

        private void moveToNext() {
            i--;
        }

        private Tweet getCurr() {
            if (i < 0) {
                return null;
            }
            return tweets.get(i);
        }
    }

    private static class Tweet {

        private static int timeCounter = 0;

        private final int id;
        private final int time;

        private Tweet(int id) {
            this.id = id;
            this.time = timeCounter++;
        }
    }
}
