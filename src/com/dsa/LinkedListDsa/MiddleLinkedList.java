package com.dsa.LinkedListDsa;
class ListNode{
    int val;
    ListNode next;
    public ListNode(int x){
        this.val = x;
    }
}

public class MiddleLinkedList {

    private static ListNode middleNode;

    public ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        if(fast == null || fast.next == null){
            System.out.println("in?");
            return slow;
        }

        return null;
    }

    public static void main(String[] args) {
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(4);
        ListNode five = new ListNode(5);
        ListNode six = new ListNode(5);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = six;


        MiddleLinkedList linkedList = new MiddleLinkedList();
        middleNode = linkedList.middleNode(one);
        System.out.println(middleNode.val);
    }
    
}
