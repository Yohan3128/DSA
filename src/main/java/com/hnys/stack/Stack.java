package com.hnys.stack;

public class Stack {

    private int[] data;
    private int TOP;
    private int capacity;

    public Stack() {
        capacity = 10;
        data = new int[capacity];
        TOP = -1;
    }

    public boolean isEmpty() {
        return TOP == -1;
    }

    public boolean isFull() {
        return TOP == capacity - 1;
    }

    public void push(int value) {
        if (isFull()) {
//            throw new IllegalStateException("Stack is full");
            resize();
        }
        data[++TOP] = value;
    }

    public int pop() {
        if (isEmpty()) {
        throw new IllegalStateException("Stack is empty");
        }
        int value = data[TOP--];
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return data[TOP];
    }

    private void resize() {
        capacity *= 2;
        int[] newData = new int[capacity];


        for (int i = 0; i <= TOP; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    public int getSize() {
        return TOP + 1;
    }


}
