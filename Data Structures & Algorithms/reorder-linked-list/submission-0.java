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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null || head.next.next == null) {
            return;
        }
        ListNode left = head;
        ListNode mover = left.next;
        ListNode right = head;

        while(right.next != null) {
            right = right.next;
        }

        while(mover != right) {
            left.next = right;
            right.next = mover;
            if(mover.next == right) {
                break;
            }
            left = mover;
            ListNode temp = mover;
            while(temp.next != right) {
                temp = temp.next;
            }
            right = temp;
            mover = mover.next;
        }
        mover.next = null;
    }
}
