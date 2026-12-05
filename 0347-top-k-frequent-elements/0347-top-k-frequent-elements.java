class Solution {
    public class Pair implements Comparable<Pair>{
        int ele;
        int freq;
        Pair(int ele,int freq){
            this.ele= ele;
            this.freq= freq;
        } 
        public int compareTo(Pair p){
            return this.freq - p.freq;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i:nums){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }
        PriorityQueue<Pair> pq= new PriorityQueue<>();
        for(int i: mp.keySet()){
            pq.add(new Pair(i,mp.get(i)));
            if(pq.size()>k) pq.remove();
        }
        int[] ans = new int[k];
        for(int i=0;i<k;i++){
            Pair p= pq.remove();
            ans[i]= p.ele;
        }
        return ans;
    }
}