package com.hnys.tree;


public class BinarySearchTree<T extends Comparable<T>> {

    Node<T> root;

    public void insert(T value) {
        root = insert(root, value);
    }

    private Node<T> insert(Node<T> node, T value) {
        if (node == null) {
            return new Node<>(value);
        }

        int result = value.compareTo(node.data);

        if (result < 0) {
            node.left = insert(node.left, value);
        } else if (result > 0) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    public boolean search(T value) {
        return search(root, value);
    }

    private boolean search(Node<T> node, T value) {
        if (node == null) {
            return false;
        }

        int result = value.compareTo(node.data);

        if (result == 0) {
            return true;
        }
        if (result < 0) {
            return search(node.left, value);
        }
        return search(node.right, value);

    }

    public boolean remove(T value) {
        root = remove(root, value);
        return true; // For simplicity, always return true
    }

    private Node<T> remove(Node<T> node, T value) {
        if (node == null) {
            return null;
        }

        int result = value.compareTo(node.data);

        if (result < 0) {
            node.left = remove(node.left, value);
        } else if (result > 0) {
            node.right = remove(node.right, value);
        } else {

            // Case 1: Node with no child
            if (node.left == null && node.right == null) {
                return null;
            }

            // Case 2: Node with only left child
            if (node.left == null) {
                return node.right;
            }
            // Case 3: Node with only right child
            if (node.right == null) {
                return node.left;
            }

            // Case 4: Two children -> Get the inorder successor (smallest in the right subtree)
            node.data = minValue(node.right);

            // Delete the inorder successor
            node.right = remove(node.right, node.data);
        }

        return node;
    }

    private T minValue(Node<T> node) {
        T minv = node.data;
        while (node.left != null) {
            minv = node.left.data;
            node = node.left;
        }
        System.out.println("Minimum value in the right subtree: " + minv);
        return minv;
    }

    private Node<T> maxValue(Node<T> node) {
        T maxv = node.data;
        while (node.right != null) {
            maxv = node.right.data;
            node = node.right;
        }
        System.out.println("Maximum value in the left subtree: " + maxv);
        return node;
    }

    public void inOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(root, result);
        System.out.println(result);
    }

    private void inOrder(Node<T> current, StringBuilder sb) {
        if (current == null) {
            return;
        }
        inOrder(current.left, sb);

        if (sb.length() > 0) {
            sb.append(", ");
        }

        sb.append(current.data);

        inOrder(current.right, sb);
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
