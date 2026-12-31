package com.hnys.tree;

public class Test {

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.add(1);
        tree.add(2);
        tree.add(3);
        tree.add(4);
        tree.add(5);

        tree.printForward();
        tree.printForward(tree.root);
        tree.printReverse(tree.root);
    }
}
