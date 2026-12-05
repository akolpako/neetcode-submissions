class Solution {
    
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> pq = new PriorityQueue<>(stones.length, (a,b) -> Integer.compare(b, a));

        for(int stone : stones) {
            pq.offer(stone);
        }

        while(pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();

            if (a != b) {
                pq.offer(a - b);
            }
        }

        return pq.isEmpty() ? 0 : pq.peek();
    }
}
