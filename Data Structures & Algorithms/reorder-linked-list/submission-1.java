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

        ArrayList<ListNode> arr = new ArrayList<>();

        ListNode temp = head;

        while(temp != null) {
            arr.add(temp);
            temp = temp.next;
        }
        
        int left = 0;
        int mover = left+1;
        int right = arr.size() - 1;

        while(left < right) {
            arr.get(left).next = arr.get(right);
            arr.get(right).next = arr.get(mover);
            if(arr.get(mover).next == arr.get(right)) {
                break;
            }
            left = mover;
            right--;
            mover = left+1;
        }
        arr.get(mover).next = null;
    }
}
