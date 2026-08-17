package com.dsa.stack;

import java.util.Stack;

class Node{
    int val;
    int minVal;

    public Node(int val, int minVal){
        this.minVal = minVal;
        this.val = val;
    }
}

public class MinStack {

    Stack<Node> stack;

    public MinStack() {
        stack = new Stack<>();
    }
    
    public void push(int value) {
        if(stack.empty()){
            stack.add(new Node(value, value));
            return;
        }

        Node topNode = stack.peek();
        int minVal = topNode.minVal;

        if(value<minVal){
            stack.push(new Node(value, value));
        } else {
            stack.push(new Node(value, minVal));
        }


    }
    
    public void pop() {
        stack.pop();
        return;
    }
    
    public int top() {
        return stack.peek().val;
    }
    
    public int getMin() {
        if(stack.size()==0){
            return -1;
        }

        return stack.peek().minVal;
        
    }
    
}
