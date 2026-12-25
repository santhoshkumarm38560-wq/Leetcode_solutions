class MedianFinder {
        List<Double> list;
        PriorityQueue<Double> min;
        PriorityQueue<Double> max;
    public MedianFinder() {
        list=new ArrayList<>();
        min=new PriorityQueue<>();
        max=new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        list.add((double)num);
        if (max.size()==0){
            max.add((double)num);
            return;
        }
        if (max.size()==min.size()){
            if ((double)num>=max.peek()){
                min.add((double)num);
                max.add(min.poll());
            }
            else{
                max.add((double)num);
            }
        }
        else{
            max.add((double)num);
            min.add(max.poll());
        }
    }
    
    public double findMedian() {
        if (list.size()%2==1){
            return max.peek();
        }
        else{
            return (min.peek()+max.peek())/2.0;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */