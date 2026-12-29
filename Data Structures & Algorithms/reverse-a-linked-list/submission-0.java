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
        ListNode prev = null;
        ListNode current = head;
        while(current != null){
            ListNode temp = current.next; // break the link to next ListNode
            current.next = prev; // pointing current ListNode to previous
            prev = current; // updating previous ListNode
            current = temp; // updating current ListNode



        }
        head = prev;
        current = head;
        return current;
    }
}
