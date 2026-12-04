class MedianFinder {
    ArrayList<Double> arr;
    public MedianFinder() {
        arr = new ArrayList<>();
    }
    
    public void addNum(int num) {
        int i = 0;
        while(i<arr.size() && arr.get(i)<(double)num)
            i++;
        arr.add(i,(double)num);
    }
    
    public double findMedian() {
        if(arr.size()%2==1)
            return arr.get(arr.size()/2);
        return (arr.get(arr.size()/2)+arr.get((arr.size()/2)-1))/2;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */