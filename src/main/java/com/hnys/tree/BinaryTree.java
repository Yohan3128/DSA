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

    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node<T> node) {
        if (node == null) {
            return;
        }

        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    private void preOrder(Node<T> node) {
        if (node == null) {
            return;
        }

        System.out.print(node.data + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void postOrder(Node<T> node) {
        if (node == null) {
            return;
        }

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + " ");
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private int size(Node<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + size(node.left) + size(node.right);
    }

    public int size() {
        return size(root);
    }

    public boolean isEmpty() {
        return root == null;
    }

    private int height(Node<T> node) {
        if (node == null) {
            return -1; // Height of an empty tree is -1
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int height() {
        return height(root);
    }

    public boolean search(T value) {
        return search(root, value);
    }

    private boolean search(Node<T> node, T value) {
        if (node == null) {
            return false;
        }
        if (node.data.equals(value)) {
            return true;
        }
        return search(node.left, value) || search(node.right, value);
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
