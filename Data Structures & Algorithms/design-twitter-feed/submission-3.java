class Twitter {
    private long timestamp = 0;
    Map<Integer, Queue<Post>> posts = new HashMap<>();
    Map<Integer, Set<Integer>> follows = new HashMap<>();

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        posts.computeIfAbsent(userId, key -> new ArrayDeque<Post>());
        Queue<Post> userPost = posts.get(userId);
        Post newPost = new Post(tweetId, timestamp++);
        if (userPost.size() < 10) userPost.offer(newPost);
        else {
            userPost.poll();
            userPost.offer(newPost);
        }
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Queue<Post> newFeed = new PriorityQueue<>(Comparator.comparingLong(p -> p.createAt));

        Set<Integer> following = new HashSet<>(follows.getOrDefault(userId, new HashSet<Integer>()));
        following.add(userId);
        for (int followId : following) {
            for (Post post : posts.getOrDefault(followId, new ArrayDeque<>())) {
                if (newFeed.size() < 10) newFeed.offer(post);
                else if (newFeed.peek().createAt < post.createAt) {
                    newFeed.poll();
                    newFeed.offer(post);
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!newFeed.isEmpty()) {
            Post post = newFeed.poll();
            result.add(post.tweetId);
        }

        Collections.reverse(result);
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        follows.computeIfAbsent(followerId, key -> new HashSet<Integer>());
        follows.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        follows.computeIfAbsent(followerId, key -> new HashSet<Integer>());
        follows.get(followerId).remove(followeeId);
    }

    class Post {
        int tweetId;
        long createAt;

        public Post(int tweetId, long createAt) {
            this.tweetId = tweetId;
            this.createAt = createAt;
        }
    }
}
