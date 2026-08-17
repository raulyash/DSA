package com.dsa.LinkedListDsa;

import java.util.HashSet;
import java.util.Set;

/**
 * InnerFindCycle1
 */
class ListNode {

    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

}

public class FindCycle1 {

    public boolean hasCycle(ListNode head) {
        ListNode curr = head;
        Set<ListNode> set = new HashSet<>();

        while (curr != null) {
            if (set.contains(curr)) {
                return true;
            }
            set.add(curr);
            curr = curr.next;
        }
        return false;
    }

    public static void main(String[] args) {
        FindCycle1 findCycle1 = new FindCycle1();
        // Creating linked list
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(4);
        ListNode five = new ListNode(5);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = one;

        System.out.println("Hai kya cycle? " + findCycle1.hasCycle(one));
    }

}
