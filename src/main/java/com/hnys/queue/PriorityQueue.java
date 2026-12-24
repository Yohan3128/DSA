package com.hnys.queue;

public class PriorityQueue {

    private int[] data;
    private int[] priorities;
    private int size;
    private int capacity;

    public PriorityQueue() {
        this.capacity = 5;
        data = new int[capacity];
        priorities = new int[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int getSize() {
        return size;
    }

    public void enqueue(int value, int priority) {

        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        data[size] = value;
        priorities[size] = priority;

        size++;

    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int highestIndex = 0;

        for (int i = 0; i < size; i++) {
            if (priorities[i] < priorities[highestIndex]) {
                highestIndex = i;
            }
        }

        int value = data[highestIndex];

        for (int i = highestIndex; i < size - 1; i++) {
            data[i] = data[i + 1];
            priorities[i] = priorities[i + 1];
        }

        size--;

        return value;
    }
}
