package algodat.tree;

import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    public int size() {
        return countNodes(this.root);
    }

    private int countNodes(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int height() {
        return computeHeight(this.root);
    }

    private int computeHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(computeHeight(node.left), computeHeight(node.right));
    }

    // Insert value into BST (ignores duplicate values)
    public void insert(int value) {
        this.root = insertRecursive(this.root, value);
    }

    private Node insertRecursive(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insertRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = insertRecursive(node.right, value);
        }
        return node;
    }

    public boolean search(int value) {
        return searchRecursive(this.root, value);
    }

    private boolean searchRecursive(Node node, int value) {
        if (node == null) {
            return false;
        }
        if (value == node.value) {
            return true;
        }
        return value < node.value
                ? searchRecursive(node.left, value)
                : searchRecursive(node.right, value);
    }

    public int findMin() {
        if (isEmpty()) {
            throw new IllegalStateException("BST is empty.");
        }
        return findMinNode(this.root).value;
    }

    private Node findMinNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public int findMax() {
        if (isEmpty()) {
            throw new IllegalStateException("BST is empty.");
        }
        Node current = this.root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    public void delete(int value) {
        this.root = deleteRecursive(this.root, value);
    }

    private Node deleteRecursive(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.value) {
            node.left = deleteRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = deleteRecursive(node.right, value);
        } else {
            // Case 1: Leaf node or Case 2: One child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // Case 3: Two children - replace with in-order successor (min of right subtree)
            Node successor = findMinNode(node.right);
            node.value = successor.value;
            node.right = deleteRecursive(node.right, successor.value);
        }

        return node;
    }

    // PreOrder: Root -> Left -> Right
    public void preOrder() {
        System.out.print("PreOrder   : ");
        preOrderRecursive(this.root);
        System.out.println();
    }

    private void preOrderRecursive(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value + " ");
        preOrderRecursive(node.left);
        preOrderRecursive(node.right);
    }

    // InOrder: Left -> Root -> Right (ascending sorted order)
    public void inOrder() {
        System.out.print("InOrder    : ");
        inOrderRecursive(this.root);
        System.out.println();
    }

    private void inOrderRecursive(Node node) {
        if (node == null) {
            return;
        }
        inOrderRecursive(node.left);
        System.out.print(node.value + " ");
        inOrderRecursive(node.right);
    }

    // PostOrder: Left -> Right -> Root
    public void postOrder() {
        System.out.print("PostOrder  : ");
        postOrderRecursive(this.root);
        System.out.println();
    }

    private void postOrderRecursive(Node node) {
        if (node == null) {
            return;
        }
        postOrderRecursive(node.left);
        postOrderRecursive(node.right);
        System.out.print(node.value + " ");
    }

    // Level Order (Breadth-First): Level by level, left to right
    public void levelOrder() {
        System.out.print("LevelOrder : ");
        if (this.root == null) {
            System.out.println("(empty)");
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            System.out.print(current.value + " ");

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        System.out.println();
    }
}
