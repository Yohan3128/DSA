package com.hnys.stack;

public class Stack {

    private int[] data;
    private int top;
    private int capacity;

    public Stack() {
        capacity = 10;
        data = new int[capacity];
        top = -1;
    }

    public void push(int value) {
        if (top < capacity - 1) {
            data[++top] = value;
        }
    }

    public int pop() {
        if (top >= 0) {
            return data[top--];
        }
        throw new IllegalStateException("Stack is empty");
    }

    public int peek() {
        if (top >= 0) {
            return data[top];
        }
        throw new IllegalStateException("Stack is empty");
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top + 1;
    }


}
