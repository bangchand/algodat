package algodat.tree;

import java.util.Arrays;

public class HeapTree {
    private int[] heap;
    private int size;
    private final boolean isMaxHeap;

    public HeapTree(boolean isMaxHeap) {
        this(16, isMaxHeap);
    }

    public HeapTree(int initialCapacity, boolean isMaxHeap) {
        if (initialCapacity < 1) {
            initialCapacity = 16;
        }
        this.heap = new int[initialCapacity];
        this.size = 0;
        this.isMaxHeap = isMaxHeap;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int leftChild(int index) {
        return 2 * index + 1;
    }

    private int rightChild(int index) {
        return 2 * index + 2;
    }

    /**
     * Returns true if 'a' has higher priority than 'b' according to heap type.
     */
    private boolean hasHigherPriority(int a, int b) {
        return this.isMaxHeap ? (a > b) : (a < b);
    }

    private void swap(int i, int j) {
        int temp = this.heap[i];
        this.heap[i] = this.heap[j];
        this.heap[j] = temp;
    }

    private void ensureCapacity() {
        if (this.size == this.heap.length) {
            this.heap = Arrays.copyOf(this.heap, this.heap.length * 2);
        }
    }

    public void insert(int value) {
        ensureCapacity();
        this.heap[this.size] = value;
        heapifyUp(this.size);
        this.size++;
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int p = parent(index);
            if (hasHigherPriority(this.heap[index], this.heap[p])) {
                swap(index, p);
                index = p;
            } else {
                break;
            }
        }
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty.");
        }
        return this.heap[0];
    }

    public int extractRoot() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty.");
        }
        int root = this.heap[0];
        this.size--;
        if (this.size > 0) {
            this.heap[0] = this.heap[this.size];
            heapifyDown(0);
        }
        return root;
    }

    private void heapifyDown(int index) {
        while (true) {
            int left = leftChild(index);
            int right = rightChild(index);
            int target = index;

            if (left < this.size && hasHigherPriority(this.heap[left], this.heap[target])) {
                target = left;
            }
            if (right < this.size && hasHigherPriority(this.heap[right], this.heap[target])) {
                target = right;
            }

            if (target != index) {
                swap(index, target);
                index = target;
            } else {
                break;
            }
        }
    }

    /**
     * Builds a heap from an existing array in O(n) time.
     */
    public void buildHeap(int[] array) {
        this.heap = Arrays.copyOf(array, Math.max(array.length, 16));
        this.size = array.length;
        for (int i = parent(this.size - 1); i >= 0; i--) {
            heapifyDown(i);
        }
    }

    // PreOrder: Root -> Left -> Right
    public void preOrder() {
        System.out.print("PreOrder   : ");
        preOrderRecursive(0);
        System.out.println();
    }

    private void preOrderRecursive(int index) {
        if (index >= this.size) {
            return;
        }
        System.out.print(this.heap[index] + " ");
        preOrderRecursive(leftChild(index));
        preOrderRecursive(rightChild(index));
    }

    // InOrder: Left -> Root -> Right
    public void inOrder() {
        System.out.print("InOrder    : ");
        inOrderRecursive(0);
        System.out.println();
    }

    private void inOrderRecursive(int index) {
        if (index >= this.size) {
            return;
        }
        inOrderRecursive(leftChild(index));
        System.out.print(this.heap[index] + " ");
        inOrderRecursive(rightChild(index));
    }

    // PostOrder: Left -> Right -> Root
    public void postOrder() {
        System.out.print("PostOrder  : ");
        postOrderRecursive(0);
        System.out.println();
    }

    private void postOrderRecursive(int index) {
        if (index >= this.size) {
            return;
        }
        postOrderRecursive(leftChild(index));
        postOrderRecursive(rightChild(index));
        System.out.print(this.heap[index] + " ");
    }

    // Level Order: In an array-based heap, elements 0..size-1 are already in level order
    public void levelOrder() {
        System.out.print("LevelOrder : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (int i = 0; i < this.size; i++) {
            System.out.print(this.heap[i] + " ");
        }
        System.out.println();
    }

    public void printHeap() {
        String type = this.isMaxHeap ? "Max-Heap" : "Min-Heap";
        System.out.print(type + " Array: [");
        for (int i = 0; i < this.size; i++) {
            System.out.print(this.heap[i]);
            if (i < this.size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
