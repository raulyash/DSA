package com.dsa.LinkedListDsa;

/**
 * ListNode
 */
class ListNode {

    int val;
    ListNode next;

    public ListNode(int x){
        this.val = x;
    }
    
}

public class RemoveNthElementFromLast {

    static ListNode head;
    int size;

    public RemoveNthElementFromLast(){
        size = 0;
    }

    public  ListNode removeNthElementFromLast(ListNode head, int n){

        ListNode pHead = new ListNode(0);
        pHead.next = head;

        // calculing size;
        ListNode curr = head;

        ListNode temp = pHead;

        while (curr != null) {
            size++;
            curr = curr.next;
        }

        int idx = size - n;

        int i = 0;

        while(i<idx){
            temp = temp.next;
            i++;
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
        
        RemoveNthElementFromLast.head = new ListNode(0);
        RemoveNthElementFromLast elementFromLast = new RemoveNthElementFromLast();
        RemoveNthElementFromLast.head = one;
        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;

       ListNode elementFromLas1 =  elementFromLast.removeNthElementFromLast(RemoveNthElementFromLast.head, 2);
       while (elementFromLas1 != null) {
        System.out.println(elementFromLas1.val);
        elementFromLas1 = elementFromLas1.next;
       }

    }
    
}
