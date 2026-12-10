class MedianFinder {

    // [0....x][x+1....100]
    //   left     right    

    private final PriorityQueue<Integer> left = new PriorityQueue<Integer>(
        (a,b) -> Integer.compare(b, a)
    );
    private final PriorityQueue<Integer> right = new PriorityQueue<Integer>();

    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        PriorityQueue<Integer> whereToPut = decideWhereToPut(num);
        whereToPut.offer(num);
        rebalanceHeaps();
    }
    
    public double findMedian() {
        if (left.size() > right.size()) {
            return left.peek();
        } else if (right.size() > left.size()) {
            return right.peek();
        } else {
            return (double)(left.peek() + right.peek()) / 2;
        }
    }

    private PriorityQueue<Integer> decideWhereToPut(int num) {
        if (left.isEmpty()) {
            return left;
        }
        Integer maxOfLeft = left.peek();

        if (num <= maxOfLeft) {
            return left;
        }

        return right;
    }

    private void rebalanceHeaps() {
        if (left.size() - right.size() == 2) {
            Integer maxOfLeft = left.poll();
            right.offer(maxOfLeft);
        } else if (right.size() - left.size() == 2) {
            Integer minOfRight = right.poll();
            left.offer(minOfRight);
        }
    }
}
