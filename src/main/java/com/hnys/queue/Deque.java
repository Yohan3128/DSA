package com.hnys.queue;

import java.security.PublicKey;

public class Deque {

    private int[] data;
    private int capacity;
    private int FRONT ;
    private int REAR ;

    public Deque() {
        capacity = 10;
        data = new int[capacity];

        FRONT = -1;
        REAR = -1;
    }

    public boolean isFull() {
        return (REAR + 1) % capacity == FRONT;
    }

    public boolean isEmpty() {
        return FRONT == -1;
    }

    public int getSize(){
        if (isEmpty()) {
            return 0;
        }
        if (REAR >= FRONT) {
            return REAR - FRONT + 1;
        } else {
            return (capacity - FRONT + (REAR + 1));
        }
    }

    public void insertFront(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }
        if (isEmpty()) {
            FRONT = 0;
            REAR = 0;
        } else {
            FRONT = (FRONT - 1 + capacity) % capacity;
        }
        data[FRONT] = value;
    }

    public void insertRear(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }
        if (isEmpty()) {
            FRONT = 0;
            REAR = 0;
        } else {
            REAR = (REAR + 1) % capacity;
        }
        data[REAR] = value;
    }

    public int deleteFront() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int value = data[FRONT];
        if (FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            FRONT = (FRONT + 1) % capacity;
        }
        return value;
    }

    public int deleteRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int value = data[REAR];
        if (FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            REAR = (REAR - 1 + capacity) % capacity;
        }
        return value;
    }

    public int peekFront() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[FRONT];
    }

    public int peekRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[REAR];
    }

    public String toString() {
        if (isEmpty()) {
            return "Deque is empty";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Deque elements: ");
        int i = FRONT;
        while (true) {
            sb.append(data[i]).append(" ");
            if (i == REAR) {
                break;
            }
            i = (i + 1) % capacity;
        }
        return sb.toString();
    }
}
