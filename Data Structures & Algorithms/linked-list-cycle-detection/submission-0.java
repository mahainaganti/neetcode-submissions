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
    public boolean hasCycle(ListNode head) {
        ListNode fast_p = head;
        ListNode slow_p = head;
        if(fast_p != null){
            while(fast_p.next != null){
                fast_p = fast_p.next.next;
                slow_p = slow_p.next;
                if(fast_p == slow_p){
                    return true;
                }
                if(fast_p == null){
                    return false;
                }
            }
            if(fast_p.next == null){
                return false;
            }
        }
        return false;
    }
}
