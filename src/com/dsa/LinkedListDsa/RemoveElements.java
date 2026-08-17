package com.dsa.LinkedListDsa;

class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }


public class RemoveElements {
 
    public ListNode removeElements(ListNode head, int val) {
        ListNode curr = head;
        while(curr != null){
            if(curr.next.val == val){
                System.out.println(curr.next.val);
                System.out.println(val);
                curr = curr.next.next;
            }
            curr = curr.next;
        }
        return curr;  
    }
    
}
