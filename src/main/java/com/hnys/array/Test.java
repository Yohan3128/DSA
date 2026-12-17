package com.hnys.array;

public class Test {
    public static void main(String[] args) {
        Array array = new Array();
        array.add(10);
        array.add(20);
        array.add(30);
        array.add(40);
        System.out.println("Size of the array: " + array.getSize());
        System.out.println("Elements in the array: " + array.toString());
        System.out.println("Element at index 2: " + array.get(2));
        System.out.println("Element at index 0 (before update): " + array.get(0));
        array.set(0, 29);
        System.out.println("Element at index 0 (after update): " + array.get(0));

        array.remove(1);
        System.out.println("Size of the array after removal: " + array.getSize());
        System.out.println("Elements in the array after removal: " + array.toString());

        array.add(1, 25);
        System.out.println("Size of the array after adding at index 1: " + array.getSize());
        System.out.println("Elements in the array after adding at index 1: "+ array.toString());

        int index = array.find(30);
        if (index != -1) {
            System.out.println("Element 30 found at index: " + index);
        } else {
            System.out.println("Element 30 not found in the array.");
        }

    }
}
