class KthLargest {
    int k;
    int[]nums;
    PriorityQueue<Integer> pq = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.nums = nums;
        for(int i: nums){
            pq.add(i);
            if(pq.size()>k) pq.remove();
        }
    }
    
    public int add(int val) {
        pq.add(val);
        if(pq.size()>k) pq.remove();
        return pq.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */