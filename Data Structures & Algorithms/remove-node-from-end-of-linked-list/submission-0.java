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
        ListNode temp = head;

        int total = 0;

        while(temp != null) {
            total++;
            temp = temp.next;
        }

        int k = total+1-n;

        return deleteKthNode(head, k);
    }
    public static ListNode deleteKthNode(ListNode head, int k) {
        if(head == null) return head;
        if(k == 1) return head.next;
        int count = 0;
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null) {
            count++;
            if(count == k) {
                prev.next = temp.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
}
