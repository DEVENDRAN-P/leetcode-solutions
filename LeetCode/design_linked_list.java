// Design Linked List [Medium]
// https://leetcode.com/problems/design-linked-list/

class ListNode{

    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
        this.next = null; 
    }
}

class MyLinkedList {
    private int size;
    private ListNode head;

    MyLinkedList() {
        head = new ListNode(0);
        size = 0;
    }
    
    public int get(int index) {
        if(index>=size) return -1;
        ListNode curr = head.next;

        for(int  i = 0;i<index;i++){
            curr = curr.next;
        }
        return curr.val;
    }
    
    public void addAtHead(int val) { 
        ListNode a = new ListNode(val);
        a.next = head.next;
        head.next = a;
        size++;
    }
    
    public void addAtTail(int val) {
        ListNode n = new ListNode(val);
        ListNode curr = head;

        while(curr.next!=null){
            curr = curr.next;
        }
        curr.next = n;
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index>size) return ;
        ListNode as = new ListNode(val);
        ListNode curr = head;
        for(int i = 0;i<index;i++){
            curr = curr.next;
        }
        as.next = curr.next;
        curr.next = as;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index>=size) return;

        ListNode curr = head;

        for(int i = 0;i<index;i++){
            curr = curr.next;
        }
        curr.next = curr.next.next;
        size--;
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