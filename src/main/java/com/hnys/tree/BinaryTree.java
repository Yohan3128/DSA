package com.hnys.tree;

public class BinaryTree {
    Node root;

    public void add(int value) {

        Node node = new Node(value);

        if (root == null) {
            root = node;
            return;
        }

        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        current.left = node;
    }


    public void printForward() {

        Node current = root;

        System.out.print("[");

        while (current != null) {
            System.out.print(current.data);

            if (current.left != null) {
                System.out.print(", ");
            }

            current = current.left;
        }
        System.out.println("]");
    }

    public void printForward(Node node){
        if (node == null) {
            return;
        }

        System.out.print(node.data + " ");
        printForward(node.left);
    }

    public void printReverse(Node node) {
        if (node == null) {
            return;
        }

        printReverse(node.left);
        System.out.print(node.data + " ");
    }
}

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
    }
}
