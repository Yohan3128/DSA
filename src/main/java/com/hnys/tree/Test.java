package com.hnys.tree;

public class Test {

    public static void main(String[] args) {

//        BinaryTree<Integer> tree = new BinaryTree<>();
//
//        tree.insert(1);
//        tree.insert(2);
//        tree.insert(3);
//        tree.insert(4);
//        tree.insert(5);
//
//        tree.inOrder(); // 2 4 5 3 1
//        tree.preOrder(); // 1 2 3 4 5
//        tree.postOrder(); // 5 4 3 2 1
//
//        System.out.println("Size: " + tree.size()); // 5
//        System.out.println("Is Empty: " + tree.isEmpty()); // false
//        System.out.println("Height: " + tree.height()); // 3
//
//        System.out.println("Contains 3: " + tree.search(3)); // true
//        System.out.println("Contains 6: " + tree.search(6)); // false


        BinarySearchTree<Integer> bst = new BinarySearchTree<>();

        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.insert(2);
        bst.insert(4);

        System.out.println("Search 4: " + bst.search(4)); // true
        System.out.println("Search 6: " + bst.search(6)); // false

        bst.remove(3);
        System.out.println("Search 3 after removal: " + bst.search(3)); // false

        bst.inOrder();

    }
}
