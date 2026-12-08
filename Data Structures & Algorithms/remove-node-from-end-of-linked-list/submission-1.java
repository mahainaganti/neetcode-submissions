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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int s = size(head);
        int index = s - n;
        int t = 0;
        if(head.next != null){
            ListNode curr = head.next;
            ListNode prev = head;
            if(t == index){
                return head.next;
            }
            t = 1;
            while(t != index){
                curr = curr.next;
                prev = prev.next;
                t++;
            }
            if(t == index){
                prev.next = curr.next;
                return head;
            }
            return head;
        }
        return null;
    }
    static int size(ListNode head){
        int size = 0;
        ListNode temp = head;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        return size;
    }
}
