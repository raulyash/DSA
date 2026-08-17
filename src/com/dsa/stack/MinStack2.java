package com.dsa.stack;

import java.util.Stack;

public class MinStack2 {

    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    public MinStack2() {
        stack = new Stack<>();
    }

    public void push(int value) {
        if (stack.empty()) {
            stack.push(value);
            minStack.push(value);
        }

        stack.push(value);

        if (value <= minStack.peek()) {
            minStack.push(value);
        } 
    }

    public void pop() {
        if (stack.empty()) {
            return;
        }

        stack.pop();

        if (stack.peek() == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        if (stack.empty()) {
            return -1;
        }

        return stack.peek();
    }

    public int getMin() {
        if(stack.empty()){
            return -1;
        }

        return minStack.peek();
    }
}
