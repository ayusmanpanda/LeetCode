class Solution {
    // METHOD 1
    // public List<Integer> findClosestElements(int[] arr, int k, int x) {
    //     int n=arr.length;
    //     List<Integer> ans = new ArrayList<>();
    //     if(x<arr[0]){
    //         for(int i=0;i<k;i++){
    //             ans.add(arr[i]);
    //         }
    //         return ans;
    //     }
    //     if(x>arr[n-1]){
    //         for(int i=n-1;i>=n-k;i--){
    //             ans.add(arr[i]);
    //         }
    //         Collections.sort(ans);
    //         return ans;
    //     }
    //     // Lower Bound
    //     int i=0;
    //     int j=n-1;
    //     int temp=n;
    //     while(i<=j){
    //         int mid = i+(j-i)/2;
    //         if(arr[mid]>=x){
    //             temp=mid;
    //             j=mid-1;
    //         }
    //         else{
    //             i=mid+1;
    //         }
    //     }
    //     i=temp-1;
    //     j=temp;
    //     while(k>0 && i>=0 && j<n){
    //         int di= Math.abs(x-arr[i]);
    //         int dj=Math.abs(x-arr[j]);
    //         if(di<=dj){
    //             ans.add(arr[i--]);
    //         }else{
    //             ans.add(arr[j++]);
    //         }
    //         k--;
    //     }
    //     while(i<0 && k>0){
    //         ans.add(arr[j++]);
    //         k--;
    //     }
    //     while(j==n && k>0){
    //         ans.add(arr[i--]);
    //         k--;
    //     }
    //     Collections.sort(ans);
    //     return ans;
    // }


    //METHOD 2
    public class Pair implements Comparable<Pair>{
        int val;
        int diff;
        Pair(int val,int diff){
            this.val=val;
            this.diff=diff;
        }
        public int compareTo(Pair p){
            if(this.diff == p.diff){
                return this.val-p.val;
            }
            return this.diff-p.diff;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i:arr){
            int diff = Math.abs(x-i);
            pq.add(new Pair(i,diff));
            if(pq.size()>k) pq.remove();
        }
        List<Integer>ans = new ArrayList<>();
        while(pq.size()>0){
            Pair p = pq.remove();
            ans.add(p.val);
        }
        Collections.sort(ans);
        return ans;
    }
}