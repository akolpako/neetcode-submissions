class Solution {
    
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> pq = new PriorityQueue<>(stones.length, (a,b) -> Integer.compare(b, a));

        for(int stone : stones) {
            pq.offer(stone);
        }

        while(pq.size() > 1) {
            Integer a = pq.poll();
            Integer b = pq.poll();

            Integer c = smash(a, b);

            if (c != null) {
                pq.offer(c);
            }
        }

        if (pq.size() > 0) {
            return pq.peek();
        } else {
            return 0;
        }
    }

    private Integer smash(Integer a, Integer b) {
        Integer result = a - b;

        if (Objects.equals(result, 0)) {
            return null;
        } else {
            return Math.abs(result);
        }
    }
}
