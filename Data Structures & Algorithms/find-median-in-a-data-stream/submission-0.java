class MedianFinder {
    // invariant: minHeap size alway <= maxHeap size (for easily get the mean when odd list)
    private Queue<Integer> maxHeap; // left list
    private Queue<Integer> minHeap; // right list

    public MedianFinder() {
        this.maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        this.minHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        int lSize = maxHeap.size();
        int rSize = minHeap.size();

        if (lSize == 0) {
            maxHeap.offer(num);
            return;
        }

        if (lSize == rSize) {
            int rPeek = this.minHeap.peek();

            if (num <= rPeek) {
                this.maxHeap.offer(num);
                return;
            }
            else {
                this.maxHeap.offer(this.minHeap.poll());
                this.minHeap.offer(num);
                return;
            }
        }
        else { // lSize > rSize
            int lPeek = this.maxHeap.peek();

            if (num >= lPeek) {
                this.minHeap.offer(num);
                return;
            }
            else {
                this.minHeap.offer(this.maxHeap.poll());
                this.maxHeap.offer(num);
                return;
            }
        }
    }
    
    public double findMedian() {
        int lSize = maxHeap.size();
        int rSize = minHeap.size();

        if (lSize == 0) return 0;

        if (lSize > rSize) return (double) this.maxHeap.peek();

        // lSize == rSize
        int lPeek = this.maxHeap.peek();
        int rPeek = this.minHeap.peek();
        return ((double) lPeek + rPeek) / 2;
    }
}
