package com.hnys.linkedlist;

public class Test {
    public static void main(String[] args) {
//
//        SinglyLinkedList list = new SinglyLinkedList();
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        System.out.println(list); // Output: 10 -> 20 -> 30 -> null
//
//        list.addFirst(50);
//        System.out.println(list); // Output: 50 -> 10 -> 20 -> 30 -> null
//
//        System.out.println("Element at index 2: " + list.get(2)); // Output: Element at index 2: 20
//
//        list.add(40, 2);
//        System.out.println(list); // Output: 50 -> 10 -> 40 -> 20 -> 30 -> null
//
//        System.out.println("Contains 40: " + list.contains(40)); // Output: Contains 40: true
//        System.out.println("Contains 60: " + list.contains(60)); // Output: Contains 60: false
//
//        list.remove(3);
//        System.out.println( list); // Output: 50 -> 10 -> 40 -> 30 -> null
//
//        list.removeFirst();
//        System.out.println(list);// Output: 10 -> 40 -> 30 -> null
//        list.removeLast();
//        System.out.println(list);// Output: 10 -> 40 -> null
//
//        System.out.println("Size: " + list.getSize()); // Output: Size: 2
//        System.out.println("Is empty: " + list.isEmpty()); // Output: Is empty: false


        DoublyLinkedList doublyLinkedList = new DoublyLinkedList();

        doublyLinkedList.add(10);
        doublyLinkedList.add("Hello");
        doublyLinkedList.add(false);
        doublyLinkedList.add(new Student("Yohan"));

        System.out.println(doublyLinkedList); // Output: 10 <-> Hello <-> false <-> Student{name='Yohan'} <->
        System.out.println("Element at index 2: " + doublyLinkedList.get(2)); // Output: Element at index 2: false

        for (int i = 0; i < 4; i++) {
            Object object = doublyLinkedList.get(i);
            if(object instanceof Student){
                Student student = (Student) object;
                System.out.println("Student name: " + student.getName());
            } else {
                System.out.println("Element at index " + i + ": " + object);
            }
        }


        DoublyLinkedList<Student> studentList = new DoublyLinkedList<>();
        studentList.add(new Student("Alice"));
        studentList.add(new Student("Bob"));

        System.out.println(studentList); // Output: Student{name='Alice'} <-> Student{name='Bob'} <->
        System.out.println("Contains Alice: " + studentList.contains(new Student("Alice"))); // Output: Contains Alice: false (because different object references)
        System.out.println("Contains Bob: " + studentList.contains(new Student("Bob"))); // Output: Contains Bob: false (because different object references)
        System.out.println("Size: " + studentList.getSize()); // Output: Size: 2

        System.out.println("Is empty: " + studentList.isEmpty()); // Output: Is empty: false

        Student student = studentList.get(0);
        System.out.println("Student at index 0: " + student.getName()); // Output: Student at index 0: Alice

    }
}

class Student{
    String name;
    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}
