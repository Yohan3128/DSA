package com.hnys.queue;

public class CircularQueue {
    private int[] queue;
    private int FRONT;
    private int REAR;
    private int size;
    private int capacity;

    public CircularQueue() {
        this.capacity = 5; // Default capacity
        this.queue = new int[capacity];
        this.FRONT = -1;
        this.REAR = -1;
        this.size = 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
           throw  new IllegalStateException("Queue is full");
        }
        if (isEmpty()) {
            FRONT = 0;
        }
        REAR = (REAR + 1) % capacity;
        queue[REAR] = value;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int value = queue[FRONT];
        if (FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            FRONT = (FRONT + 1) % capacity;
        }
        size--;
        return value;
    }

    public boolean isEmpty() {
        return FRONT == -1;
    }

    public boolean isFull() {
        return (REAR+1) % capacity == FRONT;
    }


    public int getsize() {
        return size;
    }
    public int getSize() {
        if (isEmpty()) {
            return 0;

        }
        if (FRONT <= REAR) {
            return REAR-FRONT+1;
        }
        return (capacity-FRONT)+(REAR+1);
    }
}
