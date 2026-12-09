class Twitter {

    private final Map<Integer, PriorityQueue<Tweet>> usersFeeds;
    private final Map<Integer, List<Tweet>> usersTweets;


    private final Map<Integer, Set<Integer>> followeesToFollowers; // 1 followee to n followers

    public Twitter() {
        usersFeeds = new HashMap<>();
        usersTweets = new HashMap<>();
        followeesToFollowers = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId);
        addToUsersTweets(userId, tweet);
        addToUserFollowersFeeds(userId, tweet);
        addToUsersFeed(userId, tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> top10Feed = new ArrayList<>();
        List<Tweet> extractedTweets = new ArrayList<>();
        var feed = getFeed(userId);

        int i = 0;
        while(i < 10 && !feed.isEmpty()) {
            Tweet nextTweet = feed.poll();
            top10Feed.add(nextTweet.id);
            extractedTweets.add(nextTweet);
            i++;
        }

        addAllToUsersFeed(userId, extractedTweets);
        return top10Feed;
    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        boolean added = addToFollowers(followerId, followeeId);
        if (added) {
            populateFeedWithTweetsOfFollowee(followerId, followeeId);
        }
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        removeFromFollowers(followerId, followeeId);
        clearFeedFromTweetsOfFollowee(followerId, followeeId);
    }

    private boolean addToFollowers(int followerId, int followeeId) {
        var followers = getFollowers(followeeId);

        return followers.add(followerId);
    }

    private void removeFromFollowers(int followerId, int followeeId) {
        var followers = getFollowers(followeeId);

        followers.remove(followerId);
    }

    private void populateFeedWithTweetsOfFollowee(int followerId, int followeeId) {
        var followeeTweets = getUserTweets(followeeId);
        addAllToUsersFeed(followerId, followeeTweets);
    }

    private void clearFeedFromTweetsOfFollowee(int followerId, int followeeId) {
        var followeeTweets = getUserTweets(followeeId);
        removeAllFromUsersFeed(followerId, followeeTweets);
    }

    private void addToUserFollowersFeeds(int userId, Tweet tweet) {
        var followers = getFollowers(userId);

        followers.forEach(follower -> addToUsersFeed(follower, tweet));
    }

    private void addToUsersTweets(int userId, Tweet tweet) {
        var tweets = getUserTweets(userId);

        tweets.add(tweet);
    }

    private void addAllToUsersFeed(int userId, Collection<Tweet> tweets) {
        tweets.forEach(tweet -> addToUsersFeed(userId, tweet));
    }

    private void removeAllFromUsersFeed(int userId, Collection<Tweet> tweets) {
        tweets.forEach(tweet -> removeFromUsersFeed(userId, tweet));
    }

    private void addToUsersFeed(int userId, Tweet tweet) {
        var feed = getFeed(userId);

        feed.offer(tweet);
    }

    private void removeFromUsersFeed(int userId, Tweet tweet) {
        var feed = getFeed(userId);

        feed.remove(tweet);
    }

    private List<Tweet> getUserTweets(int userId) {
        return usersTweets.computeIfAbsent(userId, i -> new ArrayList<>());
    }

    private Set<Integer> getFollowers(int followeeId) {
        return followeesToFollowers.computeIfAbsent(followeeId, i -> new HashSet<>());
    }

    private PriorityQueue<Tweet> getFeed(int userId) {
        return usersFeeds.computeIfAbsent(userId, i -> new PriorityQueue<>(
            (a, b) -> Integer.compare(b.time, a.time)
        ));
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
