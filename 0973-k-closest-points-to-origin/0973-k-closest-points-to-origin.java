class Solution {
    // TRIAL 1
    // public class Pair{
    //     int x;
    //     int y;
    //     Pair(int x,int y){
    //         this.x =x;
    //         this.y=y;
    //     }
    // }
    // public int[][] kClosest(int[][] points, int k) {
    //     HashMap<Integer,Pair> mp = new HashMap<>();
    //     PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
    //     for(int i=0;i<points.length;i++){
    //         int x = points[i][0];
    //         int y = points[i][1];
    //         int d = x*x + y*y;
    //         pq.add(d);
    //         mp.put(d,new Pair(x, y));
    //         if(pq.size()>k) pq.remove();
    //     }
    //     int[][] ans= new int[k][2];
    //     for(int i=0;i<k;i++){
    //         int minDist = pq.remove();
    //         Pair pt = mp.get(minDist);
    //         ans[i][0]= pt.x;
    //         ans[i][1]= pt.y;
    //     }
    //     return ans;
    // }

    // Trial 2
    public class Triplet implements Comparable<Triplet>{
        int d;
        int x;
        int y;
        Triplet(int d,int x,int y){
            this.d= d;
            this.x =x;
            this.y=y;
        }
        public int compareTo(Triplet t){
            return this.d- t.d;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Triplet> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<points.length;i++){
            int x = points[i][0];
            int y = points[i][1];
            int d = x*x + y*y;
            pq.add(new Triplet(d, x, y));
            if(pq.size()>k) pq.remove();
        }
        int[][] ans= new int[k][2];
        for(int i=0;i<k;i++){
            Triplet pt = pq.remove();
            ans[i][0]= pt.x;
            ans[i][1]= pt.y;
        }
        return ans;
    }
}