// Swap Nodes in Pairs [Medium]
// https://leetcode.com/problems/swap-nodes-in-pairs/

class Solution {

    public ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode first = head;
        ListNode second = head.next;


        ListNode remaining = second.next;

        
        second.next = first;

        
        first.next = swapPairs(remaining);

        return second;
    }
}