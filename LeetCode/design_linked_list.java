// Design Linked List [Medium]
// https://leetcode.com/problems/design-linked-list/

public class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
        this.next = null;
    }
}
class MyLinkedList {
    int size;
    ListNode head;
    public MyLinkedList() {
        size = 0;
        head = new ListNode(0);
    }
    
    public int get(int index) {
        if(index>=size) return -1;
        ListNode curr = head.next;
        for(int i = 0;i<index;i++){
            curr = curr.next;
        }
        return curr.val;
    }
    
    public void addAtHead(int val) {
        ListNode a = new ListNode(val);
        if(head == null){
            head = a;
        }
        a.next = head.next;
        head.next = a;        
        
        size = size+1;

    }
    
    public void addAtTail(int val) {
        ListNode dum = head;
        while(dum.next!=null){
            dum = dum.next;
        }
        dum.next = new ListNode(val);
        size = size+1;
    }
    
    public void addAtIndex(int index, int val) {
        if(index>size) return ;
        ListNode x = new ListNode(val);
        ListNode dum = head;
        for(int i=0;i<index;i++){
            dum = dum.next;
        }
        ListNode nex = dum.next;
            dum.next = x;
            x.next = nex;
        size = size+1;
    }
    
    public void deleteAtIndex(int index) {
        if(index>=size) return;
        ListNode dum = head;
        for(int i = 0;i<index;i++){
            dum = dum.next;
        }
        dum.next = dum.next.next;
        size = size-1;
    }
}


/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */

 