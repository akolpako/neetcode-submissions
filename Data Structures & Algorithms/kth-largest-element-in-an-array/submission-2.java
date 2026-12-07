class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(k + 1);

        for (int num : nums) {

            if (pq.size() < k || num > pq.peek()) {
                pq.offer(num);
            }

            if(pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();
    }
}
