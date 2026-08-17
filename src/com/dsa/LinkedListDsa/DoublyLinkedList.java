package com.dsa.LinkedListDsa;

class ListNode {
    int value;
    ListNode next;
    ListNode prev;

    public ListNode(int x) {
        value = x;
    }
}

public class DoublyLinkedList {

    public static void main(String[] args) {
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);

        one.next = two;
        two.prev = one;
        two.next = three;
        three.prev = two;

         while (one != null) {
            System.out.println("curr : " + one.value);
            if (one.next != null) {
                System.out.println("next : " + one.next.value);
            }
            if (one.prev != null) {
                System.out.println("prev : " + one.prev.value);
            }

            one = one.next;
        }
    }
}
