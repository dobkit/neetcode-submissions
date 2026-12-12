class KthLargest {
    int k;
    PriorityQueue<Integer> pq;

    public KthLargest(int k, int[] nums) {
        this.pq = new PriorityQueue<>(Arrays.stream(nums).boxed().toList());
        this.k = k;
        while (this.pq.size() > k) this.pq.poll();
    }
    
    public int add(int val) {
        if (this.pq.size() < this.k || this.pq.peek() <= val) this.pq.offer(val);
        if (this.pq.size() > this.k) this.pq.poll();
        return this.pq.peek(); 
    }
}
