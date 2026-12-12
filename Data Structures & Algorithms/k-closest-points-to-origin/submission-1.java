class Solution {
    public int[][] kClosest(int[][] points, int k) {
        if (points.length == k) return points;
        List<int[]> result = new ArrayList<>();
        // element: [index, distance]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Long.compare(distance(b), distance(a)));
        for (int i = 0; i < points.length; i++) {
            pq.offer(points[i]);

            if (pq.size() > k) pq.poll();
        }

        return pq.toArray(new int[0][]);
    }
}

private long distance(int[] point) {
    return (long) point[0] * point[0]
         + (long) point[1] * point[1];
}
