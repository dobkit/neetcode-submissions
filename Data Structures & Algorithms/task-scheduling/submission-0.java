class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> mapFreq = new HashMap<>();
        for (int i = 0; i < tasks.length; i++) {
            mapFreq.put(tasks[i], mapFreq.getOrDefault(tasks[i], 0) + 1);
        }

        Queue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        Queue<int[]> availQ = new ArrayDeque<>();

        for (int frequency : mapFreq.values()) {
            maxHeap.offer(frequency);
        }

        int idx = 0;
        while (!maxHeap.isEmpty() || !availQ.isEmpty()) {
            idx += 1;
            while (!availQ.isEmpty() && availQ.peek()[1] <= idx) {
                int[] availEle = availQ.poll();
                maxHeap.offer(availEle[0]);
            }

            if (!maxHeap.isEmpty()) {
                int heapEle = maxHeap.poll();

                if (--heapEle > 0) availQ.offer(new int[]{heapEle, idx + n + 1});
            }

        }
        return idx;
    }
}
