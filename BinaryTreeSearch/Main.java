package BinaryTreeSearch;

import java.util.*;

class BST <E extends Comparable<E>> {
    private class Node{
        E data;
        Node left;
        Node right;

        public Node(E data){
            this.data = data;
            left = right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    private Node add(E data, Node node){
        if(node ==  null)
            return new Node(data);

        if(data.compareTo(node.data)<0){
            node.left = add(data, node.left);
        }
        else{
            node.right = add(data, node.right);
        }
        return node;
    }

    public void add(E data){
        root = add(data, root);
    }

    private boolean contains(E data, Node node){
        if(node == null){
            return false;
        }
        if(data.compareTo(node.data) == 0){
            return true;
        }
        else if(data.compareTo(node.data)<0){
            return contains(data, node.left);
        }
        else{
            return contains(data, node.right);
        }
    }


    public boolean contains(E data){
        return contains(data, root);
    }


    private Node findMin(Node node) {
        while(node.left != null)
            node = node.left;
        return node;
    }

    private Node remove(E data, Node node) {
        if(node == null)
            return null;

        if(data.compareTo(node.data) < 0) {
            node.left = remove(data, node.left);
        } else if(data.compareTo(node.data) > 0) {
            node.right = remove(data, node.right);
        } else {

            if(node.left == null && node.right == null)
                return null;

            if(node.left == null)
                return node.right;
            if(node.right == null)
                return node.left;

            Node min = findMin(node.right);
            node.data = min.data;
            node.right = remove(data, node.right);


        }

        return node;
    }

    public void remove(E data) {
        root = remove(data, root);
    }

    public void preorder(Node node) {
        if(node == null)
            return;

        System.out.println(node.data);
        preorder(node.left);
        preorder(node.right);
    }

    public void inorder(Node node) {
        if(node == null)
            return;

        inorder(node.left);
        System.out.println(node.data);
        inorder(node.right);  //
    }

    public void postorder(Node node) {
        if(node == null)
            return;

        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data);
    }

    public void preorder() {
        preorder(root);
    }

    public void inorder() {
        inorder(root);
    }

    public void postorder() {
        postorder(root);
    }

    @Override
    public String toString() {
        preorder(root);
        return "";
    }
}

public class Main {

    public static void main(String[] args) {
        BST<Integer> tree = new BST<>();
        tree.add(3);
        tree.add(1);
        tree.add(5);
        tree.add(2);
        tree.add(7);

        System.out.println(tree);

        System.out.println(tree.contains(2)); // true
        System.out.println(tree.contains(10)); // false

        tree.remove(3);
        System.out.println("After remove:");
        System.out.println(tree);

        System.out.println("Preorder:");
        tree.preorder();

        System.out.println("\nInorder:");
        tree.inorder();

        System.out.println("\nPostorder:");
        tree.postorder();
    }
}