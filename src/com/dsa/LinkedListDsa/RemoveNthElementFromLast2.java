package com.dsa.LinkedListDsa;

class ListNode{
    int val;
    ListNode next;

    public ListNode(int x){
        this.val = x;
    }
}

public class RemoveNthElementFromLast2 {

    public ListNode solution(ListNode head, int n){
        ListNode pHead = new ListNode(0);
        pHead.next = head;
        ListNode curr = pHead;
        ListNode temp = pHead;
        int i = 0;
        while(i<=n){
            curr = curr.next;
            i++;
        }

        while (curr != null) {
            curr = curr.next;
            temp = temp.next;
        }

        temp.next = temp.next.next;
        return pHead.next;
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

        RemoveNthElementFromLast2 elementFromLast2 = new RemoveNthElementFromLast2();
        ListNode solution = elementFromLast2.solution(one, 2);
        System.out.println(solution);

        while(solution != null){
            System.out.println(solution.val);
            solution = solution.next;
        }
    }
}
