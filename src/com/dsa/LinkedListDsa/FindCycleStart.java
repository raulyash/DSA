package com.dsa.LinkedListDsa;

class ListNode {
    int val;
    ListNode next;

    public ListNode(int x) {
        this.val = x;
    }
}

public class FindCycleStart {

    public ListNode detectCycleStart(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        if (fast == null || fast.next == null) {
            return null;
        }

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }

        }

        ListNode curr = head;

        while (curr != slow) {
            slow = slow.next;
            curr = curr.next;
        }
        System.out.println(curr.val);
        System.out.println(slow.val);
        return curr;

    }

    public static void main(String[] args) {
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(4);
        ListNode five = new ListNode(5);
        ListNode six = new ListNode(6);
        ListNode seven = new ListNode(7);

        // 1 2 3 4 5 6 7

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = six;
        six.next = seven;
        seven.next = three;

        FindCycleStart findCycleStart = new FindCycleStart();
        findCycleStart.detectCycleStart(one);
    }

}
