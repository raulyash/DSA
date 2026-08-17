package com.dsa.LinkedListDsa;

class ListNode{
    int val;
    ListNode next;
    ListNode prev;

    public ListNode(int x){
        this.val = x;
    }
}

public class ReverseLL {

    public ListNode reverseLL(ListNode head){
        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
            System.out.println("inn");
        }

        return prev;
    }

    public static void main(String[] args) {
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(4);
        ListNode five = new ListNode(5);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;

        ReverseLL ll = new ReverseLL();
        ll.reverseLL(one);
    }    
}
