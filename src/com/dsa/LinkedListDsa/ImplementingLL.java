package com.dsa.LinkedListDsa;

class ListNode{
    int val;
    ListNode next;

    public ListNode(int x){
        this.val = x;
    }
}

public class ImplementingLL {

    ListNode head;
    int size;

    public ImplementingLL(){
        head = new ListNode(0);
        size = 0;
    }

    public int get(int index){
        ListNode curr = head;

        if(index<0){
            return -1;
        }

        if(index>=size){
            return -1;
        }

        for(int i = 0; i<=index; i++){
            curr = curr.next;
        }

        return curr.val;
    }

    public void addElementsLL(int val, int index){
        ListNode curr = head;

        if(index<0){
            return;
        }

        if(index>size){
            return;
        }

        for(int i = 0; i<index; i++){
            curr = curr.next;
        }

        ListNode newNode = new ListNode(val);
        newNode.next = curr.next;
        curr.next = newNode;
        size++;
    }
    
    public static void main(String[] args) {
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);

        one.next = two;
        two.next = three;
        three.next = null;

        ImplementingLL implementingLL = new ImplementingLL();
        implementingLL.addElementsLL(9, 0);
        System.out.println(implementingLL.get(0));
    }
}
