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

        /// output queue test

//        Front element: 10
//        Dequeued front: 1 Rear: 4
//        Dequeued element: 10
//        Front element after dequeue: 20

//        CircularQueue circularQueue = new CircularQueue();
//        circularQueue.enqueue(10);
//        circularQueue.enqueue(20);
//        circularQueue.enqueue(30);
//        circularQueue.enqueue(40);
//
//        System.out.println("Size of the queue: " + circularQueue.getsize());
//        System.out.println("Size of the queue: " + circularQueue.getSize());
//
//
//        System.out.println("Dequeued element: " + circularQueue.dequeue());
//        System.out.println("Dequeued element: " + circularQueue.dequeue());
//        System.out.println("Dequeued element: " + circularQueue.dequeue());
//
//        System.out.println(" ");
//        circularQueue.enqueue(60);
//        circularQueue.enqueue(70);
//
////        while (!circularQueue.isEmpty()) {
////            System.out.println("Dequeued element: " + circularQueue.dequeue());
////        }
//
//        System.out.println("Size of the queue: " + circularQueue.getsize());
//        System.out.println("Size of the queue: " + circularQueue.getSize());

/// output circular queue test

//        Size of the queue: 4
//        Size of the queue: 4
//        Dequeued element: 10
//        Dequeued element: 20
//        Dequeued element: 30
//
//        Size of the queue: 3
//        Size of the queue: 3


//        PriorityQueue priorityQueue = new PriorityQueue();
//        priorityQueue.enqueue(10, 2);
//        priorityQueue.enqueue(50, 1);
//        priorityQueue.enqueue(30, 4);
//        priorityQueue.enqueue(20, 3);
//
//        System.out.println("Size of the queue: " + priorityQueue.getSize());
//
//        System.out.println("Dequeued element with highest priority: " + priorityQueue.dequeue());
//        System.out.println("Dequeued element with highest priority: " + priorityQueue.dequeue());
//        System.out.println("Dequeued element with highest priority: " + priorityQueue.dequeue());
//        System.out.println("Dequeued element with highest priority: " + priorityQueue.dequeue());

        /// output priority queue test

//        Size of the queue: 4
//        Dequeued element with highest priority: 50
//        Dequeued element with highest priority: 10
//        Dequeued element with highest priority: 20
//        Dequeued element with highest priority: 30


        Deque deque = new Deque();
        deque.insertFront(10);
        deque.insertFront(20);
        deque.insertRear(30);
        deque.insertRear(40);

        System.out.println("Front element: " + deque.peekFront());
        System.out.println("Rear element: " + deque.peekRear());

        System.out.println("Deque elements: " + deque);
        System.out.println("Size of the deque: " + deque.getSize());

        System.out.println("Removed from front: " + deque.deleteFront());
        System.out.println("Removed from rear: " + deque.deleteRear());
        System.out.println("Deque elements after removal: " + deque);

        System.out.println("Front element: " + deque.peekFront());
        System.out.println("Rear element: " + deque.peekRear());

        /// output deque test

//        Front element: 20
//        Rear element: 40
//        Deque elements: Deque elements: 20 10 30 40
//        Size of the deque: 4
//        Removed from front: 20
//        Removed from rear: 40
//        Deque elements after removal: Deque elements: 10 30
//        Front element: 10
//        Rear element: 30

    }
}
