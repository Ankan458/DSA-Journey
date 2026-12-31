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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || k == 0) return head;

        ListNode tail = head;
        int len = 1;

        while(tail.next != null) {
            tail = tail.next;
            len++;
        }

        if(k % len == 0) return head;
        k = k % len;

        tail.next = head;

        ListNode newTail = head;

        int steps = len - k;
        while(steps-- > 1) newTail = newTail.next;

        head = newTail.next;
        newTail.next = null;

        return head;
    }
}