
class Twitter {
    private long timestamp = 0;

    Map<Integer, Queue<Post>> posts = new HashMap<>();
    Map<Integer, Set<Integer>> follows = new HashMap<>();

    public Twitter() {

    }

    public void postTweet(int userId, int tweetId) {
        posts.computeIfAbsent(userId, key -> new ArrayDeque<>());
        Queue<Post> userPost = posts.get(userId);

        Post newPost = new Post(tweetId, timestamp++);

        if (userPost.size() < 10) {
            userPost.offer(newPost);
        } else {
            userPost.poll();
            userPost.offer(newPost);
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();

        // Max-heap: newest tweet first
        PriorityQueue<TweetNode> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(
                b.post.createAt,
                a.post.createAt
            )
        );

        // Include the current user
        Set<Integer> following = new HashSet<>(
            follows.getOrDefault(userId, Collections.emptySet())
        );
        following.add(userId);

        // Initialize heap with the newest tweet of each user
        for (int followId : following) {
            Queue<Post> userPosts = posts.get(followId);

            if (userPosts == null || userPosts.isEmpty()) {
                continue;
            }

            // Convert to a list for indexed access
            List<Post> tweetList = new ArrayList<>(userPosts);

            int index = tweetList.size() - 1;

            pq.offer(new TweetNode(
                followId,
                index,
                tweetList.get(index),
                tweetList
            ));
        }

        // K-way merge
        while (!pq.isEmpty() && result.size() < 10) {
            TweetNode node = pq.poll();

            result.add(node.post.tweetId);

            // Get the next older tweet from the same user
            int nextIndex = node.index - 1;

            if (nextIndex >= 0) {
                pq.offer(new TweetNode(
                    node.userId,
                    nextIndex,
                    node.postList.get(nextIndex),
                    node.postList
                ));
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        follows.computeIfAbsent(
            followerId,
            key -> new HashSet<>()
        );
        follows.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = follows.get(followerId);

        if (followees != null) {
            followees.remove(followeeId);
        }
    }

    class Post {
        int tweetId;
        long createAt;

        public Post(int tweetId, long createAt) {
            this.tweetId = tweetId;
            this.createAt = createAt;
        }
    }

    class TweetNode {
        int userId;
        int index;
        Post post;
        List<Post> postList;

        public TweetNode(
            int userId,
            int index,
            Post post,
            List<Post> postList
        ) {
            this.userId = userId;
            this.index = index;
            this.post = post;
            this.postList = postList;
        }
    }
}
