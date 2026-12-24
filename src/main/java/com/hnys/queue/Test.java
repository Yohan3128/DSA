package com.hnys.queue;

public class Test {
    public static void main(String[] args) {
//        Queue queue = new Queue();
//        queue.enqueue(10);
//        queue.enqueue(20);
//        queue.enqueue(30);
//        queue.enqueue(40);
//        queue.enqueue(50);
//
//        System.out.println("Front element: " + queue.peek());
//        System.out.println("Dequeued element: " + queue.dequeue());
//        System.out.println("Front element after dequeue: " + queue.peek());

        CircularQueue circularQueue = new CircularQueue();
        circularQueue.enqueue(10);
        circularQueue.enqueue(20);
        circularQueue.enqueue(30);
        circularQueue.enqueue(40);

        System.out.println("Size of the queue: " + circularQueue.getsize());
        System.out.println("Size of the queue: " + circularQueue.getSize());


        System.out.println("Dequeued element: " + circularQueue.dequeue());
        System.out.println("Dequeued element: " + circularQueue.dequeue());
        System.out.println("Dequeued element: " + circularQueue.dequeue());

        System.out.println(" ");
        circularQueue.enqueue(60);
        circularQueue.enqueue(70);

//        while (!circularQueue.isEmpty()) {
//            System.out.println("Dequeued element: " + circularQueue.dequeue());
//        }

        System.out.println("Size of the queue: " + circularQueue.getsize());
        System.out.println("Size of the queue: " + circularQueue.getSize());

    }
}
