package algodat.tree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {
    private TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    public BinaryTree(Object rootValue) {
        this.root = new TreeNode(rootValue);
    }

    public TreeNode getRoot() {
        return this.root;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    public boolean isEmpty() {
        return this.root == null;
    }

    /**
     * Inserts a new value into the binary tree in level-order (left to right),
     * keeping the tree complete.
     */
    public void insert(Object value) {
        TreeNode newNode = new TreeNode(value);
        if (this.root == null) {
            this.root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            } else {
                queue.add(current.getLeft());
            }

            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            } else {
                queue.add(current.getRight());
            }
        }
    }

    public int size() {
        return countNodes(this.root);
    }

    private int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }

    public int height() {
        return computeHeight(this.root);
    }

    private int computeHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = computeHeight(node.getLeft());
        int rightHeight = computeHeight(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // PreOrder: Root -> Left -> Right
    public void preOrder() {
        System.out.print("PreOrder   : ");
        preOrderRecursive(this.root);
        System.out.println();
    }

    private void preOrderRecursive(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.getValue() + " ");
        preOrderRecursive(node.getLeft());
        preOrderRecursive(node.getRight());
    }

    // InOrder: Left -> Root -> Right
    public void inOrder() {
        System.out.print("InOrder    : ");
        inOrderRecursive(this.root);
        System.out.println();
    }

    private void inOrderRecursive(TreeNode node) {
        if (node == null) {
            return;
        }
        inOrderRecursive(node.getLeft());
        System.out.print(node.getValue() + " ");
        inOrderRecursive(node.getRight());
    }

    // PostOrder: Left -> Right -> Root
    public void postOrder() {
        System.out.print("PostOrder  : ");
        postOrderRecursive(this.root);
        System.out.println();
    }

    private void postOrderRecursive(TreeNode node) {
        if (node == null) {
            return;
        }
        postOrderRecursive(node.getLeft());
        postOrderRecursive(node.getRight());
        System.out.print(node.getValue() + " ");
    }

    // Level Order (Breadth-First): Level by level, left to right
    public void levelOrder() {
        System.out.print("LevelOrder : ");
        if (this.root == null) {
            System.out.println("(empty)");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.getValue() + " ");

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
        System.out.println();
    }
}
