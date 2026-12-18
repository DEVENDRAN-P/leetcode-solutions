// Remove Nth Node From End of List [Medium]
// https://leetcode.com/problems/remove-nth-node-from-end-of-list/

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
        if(head == null) return null;
        int count = 0;
        ListNode dummy = head;
        while(dummy!=null ){
            count++;
            dummy = dummy.next;
        }

        if(n==count) return head.next;
        dummy = head;
        for(int i =1;i<count-n;i++){
            dummy = dummy.next;
        }
 
        dummy.next = dummy.next.next;
        return head;
    }
}