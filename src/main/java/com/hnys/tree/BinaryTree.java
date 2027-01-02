package com.hnys.tree;

public class BinaryTree<T> {

    Node<T> root;

    public void insert(T value) {
        root = insert(root, value, 0);
    }

    private Node<T> insert(Node<T> node, T value, int level) {
        if (node == null) {
            return new Node<>(value);
        }

        if (level % 2 == 0) {
            System.out.println("Moving left at level " + level + " for value: " + value);
            node.left = insert(node.left, value, level + 1);
        } else {
            System.out.println("Moving right at level " + level + " for value: " + value);
            node.right = insert(node.right, value, level + 1);
        }

        return node;
    }


    public class Node<T> {
        private T data;
        private Node<T> left;
        private Node<T> right;

        public Node(T data) {
            this.data = data;
        }
    }
}
