class Solution {
    public int lastStoneWeight(int[] stones) {
        if (stones.length == 0) return 0;
        if (stones.length == 1) return stones[0];

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Comparator.reverseOrder());

        for (int stone : stones) {
            pq.offer(stone);
        }

        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            int x = a - b;
            if (x > 0) pq.offer(x);
        }

        return pq.size() == 1 ? pq.peek() : 0;
    }
}
