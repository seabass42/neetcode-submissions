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
        if (head.next == null) return null;

        ListNode end = head;
        for (int i = 0; i < n; i++){
            end = end.next;
        }
        ListNode ans = head;
        ListNode prev = new ListNode();
        prev.next = head;
        while (end != null) {
            end = end.next;
            ans = ans.next;
            prev = prev.next;
        }
        if (prev.next == head) {
            head = head.next;
        } else {
            prev.next = prev.next.next;
        }
        return head;
    }
}
