package com.dsa.LinkedListDsa;

import java.util.HashMap;
import java.util.HashSet;

/** class ListNode {
    int val;
    ListNode next;

    public ListNode(int x) {
        this.val = x;
    }
}*/

public class FindCycleIndex {

    public int findCycleIndex(ListNode head) {
        ListNode curr = head;
        // Extra space O(n)
        HashMap<ListNode, Integer> map = new HashMap<>();
        int counter = 0;
        while (curr != null) {
            if (map.containsKey(curr)) {
                return map.get(curr);
            } else {
                map.put(curr, counter);
                curr = curr.next;
                counter++;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        FindCycleIndex findCycleIndex = new FindCycleIndex();

        ListNode one = new ListNode(0);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(1);
        ListNode five = new ListNode(6);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = three;

        System.out.println(findCycleIndex.findCycleIndex(one));
    }

}
