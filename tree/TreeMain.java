public class TreeMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Binary Tree & Traversals");
        System.out.println("==============================================");
        /*
         * Constructed Binary Tree:
         *         1
         *       /   \
         *      2     3
         *     / \   / \
         *    4   5 6   7
         */
        BinaryTree tree = new BinaryTree();
        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }

        System.out.println("Size   : " + tree.size());
        System.out.println("Height : " + tree.height());
        tree.preOrder();    // Expected: 1 2 4 5 3 6 7
        tree.inOrder();     // Expected: 4 2 5 1 6 3 7
        tree.postOrder();   // Expected: 4 5 2 6 7 3 1
        tree.levelOrder();  // Expected: 1 2 3 4 5 6 7

        System.out.println("\n==============================================");
        System.out.println("2. Max-Heap Tree");
        System.out.println("==============================================");
        HeapTree maxHeap = new HeapTree(true);
        int[] values = {10, 20, 15, 30, 40, 5, 25};
        for (int val : values) {
            maxHeap.insert(val);
        }

        maxHeap.printHeap();
        System.out.println("Root (Max) : " + maxHeap.peek());
        maxHeap.preOrder();
        maxHeap.inOrder();
        maxHeap.postOrder();
        maxHeap.levelOrder();

        System.out.println("Extract Max: " + maxHeap.extractRoot());
        maxHeap.printHeap();

        System.out.println("\n==============================================");
        System.out.println("3. Min-Heap Tree (buildHeap from array)");
        System.out.println("==============================================");
        HeapTree minHeap = new HeapTree(false);
        minHeap.buildHeap(values);

        minHeap.printHeap();
        System.out.println("Root (Min) : " + minHeap.peek());
        minHeap.preOrder();
        minHeap.inOrder();
        minHeap.postOrder();
        minHeap.levelOrder();

        System.out.println("Extract Min: " + minHeap.extractRoot());
        minHeap.printHeap();

        System.out.println("\n==============================================");
        System.out.println("4. Binary Search Tree & Traversals");
        System.out.println("==============================================");
        /*
         * Constructed BST:
         *         50
         *       /    \
         *      30    70
         *     / \   / \
         *    20 40 60 80
         */
        BinarySearchTree bst = new BinarySearchTree();
        int[] bstValues = {50, 30, 70, 20, 40, 60, 80};
        for (int val : bstValues) {
            bst.insert(val);
        }

        System.out.println("Size       : " + bst.size());
        System.out.println("Height     : " + bst.height());
        System.out.println("Min        : " + bst.findMin());
        System.out.println("Max        : " + bst.findMax());
        System.out.println("Search 40  : " + bst.search(40));
        System.out.println("Search 99  : " + bst.search(99));
        bst.preOrder();    // Expected: 50 30 20 40 70 60 80
        bst.inOrder();     // Expected: 20 30 40 50 60 70 80
        bst.postOrder();   // Expected: 20 40 30 60 80 70 50
        bst.levelOrder();  // Expected: 50 30 70 20 40 60 80

        System.out.println("\nDelete 20 (leaf), 30 (one child), and 50 (two children):");
        bst.delete(20);
        bst.delete(30);
        bst.delete(50);
        bst.inOrder();     // Expected: 40 60 70 80
        bst.levelOrder();  // Expected: 60 40 70 80
    }
}
