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
        ListNode head;
        while(list1 != null && list2 != null){
            if(list1<list2){
                head.next = list1;
                head.next.next = list2;
                head = head.next.next;
                
            }
            else{
                head.next = list2;
                head.next.next = list1;
                head = head.next.next;
            }
            list1 = list1.next;
            list2 = list2.next;

        }


        
    }
}