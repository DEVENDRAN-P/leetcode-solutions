// Reverse Linked List II [Medium]
// https://leetcode.com/problems/reverse-linked-list-ii/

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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left == right){
            return head;
        }
     ListNode dum = new ListNode(0);
     dum.next = head;
     ListNode prel = dum;

     for(int i = 1;i<left;i++){
        prel = prel.next;
     }

     ListNode curr = prel.next;
    ListNode prev = null;

    for(int j = left; j<=right;j++){
        ListNode nex = curr.next;
        curr.next = prev;
        prev = curr;
        curr = nex;
    }
    ListNode fir = prel.next;
    prel.next = prev;
    fir.next = curr;
    return dum.next;

    }
}