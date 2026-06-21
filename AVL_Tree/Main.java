package AVL_Tree;

import java.util.*;


/*
// Lab 5
Non Linear: AVL Tree
// All operations best, avg, O(logn)
 */

class AVL <E extends Comparable<E>> {
    private class Node {
        E data;
        Node left;
        Node right;
        int height;

        public Node(E data) {
            this.data = data;
            left = right = null;
            height = 1;
        }
    }

    private int height(Node node){
        return (node == null) ? 0 : node.height;
    }

    private int getBalanceFactor(Node node){
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    private Node root = null;

    private Node leftRotation(Node node) {
        Node y = node.right;
        Node betta = y.left;

        y.left = node;
        node.right = betta;


        node.height = 1 + Math.max(height(node.left), height(node.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    private Node rightRotation(Node node) {
        Node y = node.left;
        Node betta = y.right;

        y.right = node;
        node.left = betta;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    private Node add(E data, Node node) {
        if(node == null)
            return new Node(data);

        if(data.compareTo(node.data) < 0)
            node.left = add(data, node.left);
        else
            node.right = add(data, node.right);

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int bf = getBalanceFactor(node);

        if(bf>1 && data.compareTo(node.left.data) > 0){
            node.left = leftRotation(node.left);
            return rightRotation(node);}




        return node;
    }

    public void add(E data) {
        root = add(data, root);
    }

    private boolean contains(E data, Node node){
        if(node == null)
            return false;

        if(data.compareTo(node.data) == 0)
            return true;
        else if(data.compareTo(node.data) < 0)
            return contains(data, node.left);
        else
            return contains(data, node.right);
    }

    public boolean contains(E data) {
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

        if(data.compareTo(node.data)<0){
            node.left = remove(data, node.left);}
        else if(data.compareTo(node.data)>0){
            node.right = remove(data, node.right);}
        else {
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


        node.height = 1 + Math.max(height(node.left), height(node.right));
        int bf = getBalanceFactor(node);



        if(bf > 1 && getBalanceFactor(node.left) >= 0)
            return rightRotation(node);

        if(bf > 1 && getBalanceFactor(node.left) < 0) {
            node.left = leftRotation(node.left);
            return rightRotation(node);
        }

        if(bf < -1 && getBalanceFactor(node.right) <= 0)
            return leftRotation(node);

        if(bf < -1 && getBalanceFactor(node.right) > 0) {
            node.right = rightRotation(node.right);
            return leftRotation(node);
        }

        return node;
    }

    public void remove(E data) {
        root = remove(data, root);
    }

    private void preorder(Node node) {
        if(node == null)
            return;

        System.out.println(node.data);
        preorder(node.left);
        preorder(node.right);
    }

    @Override
    public String toString() {
        preorder(root);
        return "";
    }
}


public class Main {

    public static void main(String[] args) {
        AVL<Integer> tree = new AVL<>();
        tree.add(1);
        tree.add(2);
        tree.add(5);
        tree.add(8);
        tree.add(0);

        System.out.println(tree);
        System.out.println(tree.contains(10));

        tree.remove(5);
        System.out.println(tree);
    }
}

