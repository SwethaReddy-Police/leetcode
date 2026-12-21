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
    public ListNode removeNodes(ListNode head) {

        // Reverse linked list
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;

        // Traverse and remove smaller nodes
        curr = head;
        int max = curr.val;

        while(curr != null && curr.next != null) {

            if(curr.next.val < max) {
                curr.next = curr.next.next;
            }
            else {
                curr = curr.next;
                max = curr.val;
            }
        }

        // Reverse again
        prev = null;
        curr = head;

        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}