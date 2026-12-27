class MedianFinder {
    private Queue<Integer> sh;
    private Queue<Integer>  lh;
    public MedianFinder() {
        sh = new PriorityQueue<>((a,b)-> b-a);
        lh = new PriorityQueue<>((a,b)-> a,b);
        
    }
    
    public void addNum(int num) {
        sh.add(num);
        if(!lh.isEmpty() && sh.peek()> lh.peek() || sh.size()- lh.size()>1){
            lh.add(sh.poll());
        }
        if (largeHeap.size() - smallHeap.size() > 1) {
            smallHeap.add(largeHeap.poll());
        }
        
    }
    
    public double findMedian() {
         if (smallHeap.size() == largeHeap.size()) {
            return (double) (largeHeap.peek() + smallHeap.peek()) / 2;
        } else if (smallHeap.size() > largeHeap.size()) {
            return (double) smallHeap.peek();
        } else {
            return (double) largeHeap.peek();
        }
        
    }
}
