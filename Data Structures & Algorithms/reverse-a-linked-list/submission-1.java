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
    public ListNode reverseList(ListNode head) {
        if(head == null) {
            return null;
        }

        ListNode previous = null;
        ListNode current = head;
        ListNode next = current.next;

        while(next != null) {
            current.next = previous;
            previous = current;
            current = next;
            next = current.next;
        }

        current.next = previous;

        return current;
    }
}
