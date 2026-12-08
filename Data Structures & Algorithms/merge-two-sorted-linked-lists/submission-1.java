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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newlist = null;
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode newtemp = newlist;
        if(list1 != null && list2 != null){
            while(temp1 != null && temp2 != null){
                if(temp1.val <= temp2.val){
                    if(newlist == null){
                        newlist = temp1;
                        newtemp = newlist;
                    }
                    else{
                        newtemp.next = temp1;
                        newtemp = newtemp.next;
                    }
                    temp1 = temp1.next;
                }
                else{
                    if(newlist == null){
                        newlist = temp2;
                        newtemp = newlist;
                    }
                    else{
                        newtemp.next = temp2;
                        newtemp = newtemp.next;
                    }
                    temp2 = temp2.next;
                }
            }
            if(temp1 == null && temp2 != null){
                while(temp2 != null){
                    newtemp.next = temp2;
                    newtemp = newtemp.next;
                    temp2 = temp2.next;
                }
                return newlist;
            }
            if(temp1 != null && temp2 == null){
                while(temp1 != null){
                    newtemp.next = temp1;
                    newtemp = newtemp.next;
                    temp1 = temp1.next;
                }
                return newlist;
            }
            return newlist;
        }
        if(list1 == null && list2 != null){
            while(temp2 != null){
                if(newlist == null){
                    newlist = temp2;
                    newtemp = newlist;
                    temp2 = temp2.next;
                }else{
                    newtemp.next = temp2;
                    newtemp = newtemp.next;
                    temp2 = temp2.next;
                }
            }
            return newlist;
        }
        if(list1 != null && list2 == null){
            while(temp1 != null){
                if(newlist == null){
                    newlist = temp1;
                    newtemp = newlist;
                    temp1 = temp1.next;
                }else{
                    newtemp.next = temp1;
                    newtemp = newtemp.next;
                    temp1 = temp1.next;
                }
            }
            return newlist;
        }
        return newlist;
    }
}