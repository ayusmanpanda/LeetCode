/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode ans = new ListNode();
        ListNode temp= ans;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(ListNode root:lists){
            while(root!=null){
                pq.add(root.val);
                root = root.next;
            } 
        }
        while(pq.size()>0){
            temp.next = new ListNode(pq.remove());
            temp = temp.next;
        }
        return ans.next;
    }
}