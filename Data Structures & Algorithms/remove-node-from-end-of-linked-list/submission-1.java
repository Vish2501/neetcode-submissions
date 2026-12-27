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
        ListNode first = head;
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode second = dummy;

        while(n > 0){
            first = first.next;
            n--;
        }
        
        while(first != null){
            // first = first.next;
            second = second.next;

        }
        System.out.println(first.val);
        System.out.println(second.val);
        second.next = first;



        return head;

    }
}
