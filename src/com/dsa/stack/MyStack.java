package com.dsa.stack;

import java.util.ArrayList;
import java.util.Stack;

public class MyStack {

    ArrayList<Integer> list;

    public MyStack(){
        list = new ArrayList<>();
    }

    public int top(){
        return list.get(list.size()-1);
    }

    public void push(int element){
        list.add(element);
    }

    public boolean isEmpty(){
        return list.size() == 0;
    }

    public boolean pop(){
        if(list.size()==0){
            return false;
        }
        list.remove(list.size()-1);
        return true;
    }
    
    public static void main(String[] args) {
        MyStack myStack = new MyStack();
        myStack.push(100);
        myStack.push(200);
        myStack.push(300);

        System.out.println(myStack.top());
        System.out.println(myStack.pop());
        System.out.println(myStack.top());

        Stack<Integer> stack = new Stack<>();
    }
}
