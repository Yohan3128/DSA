package com.hnys.queue;

public class Queue {

    private int[] data;
    private int FRONT;
    private int REAR;
    private int capacity;

    public Queue() {
        capacity = 5;
        data = new int[capacity];
        FRONT = -1;
        REAR = -1;
    }


    public boolean isEmpty() {
        return FRONT == -1;
    }

    public boolean isFull() {
        return REAR == capacity - 1;
    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        if (isEmpty()) {
            FRONT = 0;
        }
        REAR++;
        data[REAR] = value;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int value = data[FRONT];

        if (FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            FRONT++;
        }

        System.out.println("Dequeued front: " + FRONT + " Rear: " + REAR);
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return data[FRONT];
    }

}
