package com.dsa.LinkedListDsa;

import java.util.HashSet;

/**
 * InnerIntersectionPointLL
 */
class ListNode {

    int val;
    ListNode next;

    public ListNode(int x) {
        this.val = x;
    }

}

public class IntersectionPointLL {

    private static ListNode output;

    public ListNode intersectionPointLL(ListNode headA, ListNode headB) {
        ListNode currheadA = headA;
        ListNode currheadB = headB;

        while (currheadA != currheadB) {
            System.out.println("in");
            currheadA = currheadA == null ? headB : currheadA.next;
            currheadB = currheadB == null ? headA : currheadB.next;
        }

        return currheadA;
    }

    public ListNode intersectionUsingHashSet(ListNode headA, ListNode headB){
        HashSet<ListNode> set = new HashSet<>();
        ListNode currA = headA;
        ListNode currB = headB;
        while(currA != null){
            set.add(currA);
            currA = currA.next;
        }

        while (currA != currB) {
            if(set.contains(currB)){
                return currB;
            }else{
                currA = currA.next;
                currB = currB.next;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        ListNode oneA = new ListNode(1);
        ListNode twoA = new ListNode(2);
        

        ListNode twoB = new ListNode(2);
        ListNode threeB = new ListNode(3);
        oneA.next = twoA;
        // twoA.next = twoB;

        twoB.next = threeB;
        IntersectionPointLL intersectionPointLL = new IntersectionPointLL();
        output = intersectionPointLL.intersectionUsingHashSet(oneA, twoB);
        System.out.println(output.val);
    }

}
