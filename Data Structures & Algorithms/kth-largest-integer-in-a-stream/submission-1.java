class KthLargest {

    private final PriorityQueue<Integer> queue;
    private final int k;

    public KthLargest(int k, int[] nums) {
        queue = new PriorityQueue<>(k + 1, (a, b) -> Integer.compare(a, b));
        this.k = k;
        for (int n : nums) {
            this.add(n);
        }
    }
    
    public int add(int val) {
        queue.offer(val);

        if (queue.size() > k) {
            queue.poll();
        }

        return queue.peek();
    }
}
