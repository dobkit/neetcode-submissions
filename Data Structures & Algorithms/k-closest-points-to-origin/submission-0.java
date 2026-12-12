class Solution {
    public int[][] kClosest(int[][] points, int k) {
        if (points.length == k) return points;
        List<int[]> result = new ArrayList<>();
        // element: [index, distance]
        PriorityQueue<DistanceIndex> pq = new PriorityQueue<>((a, b) -> Double.compare(b.distance, a.distance));
        for (int i = 0; i < points.length; i++) {
            pq.offer(new DistanceIndex(i, Math.sqrt(points[i][0] * points[i][0] + points[i][1] * points[i][1])));
            if (pq.size() > k) pq.poll();
        }

        while (!pq.isEmpty()) {
            DistanceIndex distanceObj = pq.poll();
            result.add(points[distanceObj.index]);
        }
        return result.toArray(new int[0][]);
    }
}

class DistanceIndex {
    int index;
    double distance;

    public DistanceIndex(int index, double distance) {
        this.index = index;
        this.distance = distance;
    }
}
