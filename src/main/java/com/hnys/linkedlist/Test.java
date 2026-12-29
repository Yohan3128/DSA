package com.hnys.linkedlist;

public class Test {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list); // Output: 10 -> 20 -> 30 -> null

        list.addFirst(50);
        System.out.println(list); // Output: 50 -> 10 -> 20 -> 30 -> null

        System.out.println("Element at index 2: " + list.get(2)); // Output: Element at index 2: 20

        list.add(40, 2);
        System.out.println(list); // Output: 50 -> 10 -> 40 -> 20 -> 30 -> null
    }
}
