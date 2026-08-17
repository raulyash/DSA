package com.dsa.LinkedListDsa;

class ListNode {
    int val;
    ListNode next;

    public ListNode(int x) {
        this.val = x;
    }
}

public class FindCycleIndex2 {

    public ListNode getElement(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head.next;
        while (slow != fast) {
            if(fast == null || fast.next == null){
                return null;
            }

            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return slow;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        FindCycleIndex2 findCycle2 = new FindCycleIndex2();
        ListNode one = new ListNode(1);
        ListNode two = new ListNode(2);
        ListNode three = new ListNode(3);
        ListNode four = new ListNode(4);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = null;

        System.out.println(findCycle2.getElement(one));
    }

}
