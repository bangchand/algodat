| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[ Tree ]** | [Graph](GRAPH.md) | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Tree (`algodat.tree`)

Hierarchical tree data structures supporting all four standard traversals: **PreOrder**, **InOrder**, **PostOrder**, and **LevelOrder (BFS)**.

---

## Overview

| Class | Role | Representation |
| :--- | :--- | :--- |
| `TreeNode` | Binary tree node | `value` (`Object`), `left`, `right` |
| `BinaryTree` | Complete binary tree (level-order insertion) | Linked `TreeNode` structure |
| `BinarySearchTree` | Ordered integer BST (`left < node < right`) | Private `Node` (`int value`, `left`, `right`) |
| `HeapTree` | Configurable Min-Heap or Max-Heap | Dynamic resizing `int[]` array |

---

## API Reference

### `BinaryTree`
* `insert(Object value)` — inserts level-by-level (left to right) using a BFS queue.
* `size()`, `height()`, `isEmpty()`, `getRoot()`, `setRoot(TreeNode)`
* Traversals: `preOrder()`, `inOrder()`, `postOrder()`, `levelOrder()`

### `BinarySearchTree`
* `insert(int value)` — recursive BST insertion (ignores duplicates).
* `search(int value)` — returns `boolean`.
* `findMin()` / `findMax()` — returns extreme values (`IllegalStateException` if empty).
* `delete(int value)` — handles all 3 cases: leaf node, one child, and two children (replaces with in-order successor from right subtree).
* `size()`, `height()`, `isEmpty()`
* Traversals: `preOrder()`, `inOrder()` *(ascending sorted output)*, `postOrder()`, `levelOrder()`

### `HeapTree`
* `HeapTree(boolean isMaxHeap)` / `HeapTree(int initialCapacity, boolean isMaxHeap)`
* `insert(int value)` — appends and runs `heapifyUp`.
* `peek()` — returns min or max root (`IllegalStateException` if empty).
* `extractRoot()` — removes root, swaps last element to index `0`, runs `heapifyDown`.
* `buildHeap(int[] array)` — Floyd's bottom-up heap construction in `O(n)`.
* `size()`, `isEmpty()`, `printHeap()`
* Traversals: `preOrder()`, `inOrder()`, `postOrder()`, `levelOrder()` *(array order)*

---

## Time & Space Complexity

| Operation | `BinaryTree` | `BinarySearchTree` | `HeapTree` |
| :--- | :---: | :---: | :---: |
| `insert` | `O(n)` *(BFS slot)* | `O(h)` *(avg `O(log n)`, worst `O(n)`)* | `O(log n)` *(amortized)* |
| `search` | `O(n)` | `O(h)` *(avg `O(log n)`, worst `O(n)`)* | `O(n)` |
| `delete` / `extractRoot` | — | `O(h)` | `O(log n)` |
| `findMin` / `findMax` / `peek` | — | `O(h)` | `O(1)` *(root only)* |
| `buildHeap` | — | — | `O(n)` |
| Traversals (Pre/In/Post/Level) | `O(n)` | `O(n)` | `O(n)` |

*(where `h` is the tree height; `h = O(log n)` when balanced, `O(n)` when skewed.)*

---

## Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.HeapTree;

BinarySearchTree bst = new BinarySearchTree();
for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
    bst.insert(v);
}
bst.inOrder();          // 20 30 40 50 60 70 80
bst.delete(50);         // replaces root with in-order successor (60)
bst.levelOrder();       // 60 30 70 20 40 80

HeapTree minHeap = new HeapTree(false);
minHeap.buildHeap(new int[]{10, 20, 15, 30, 40, 5, 25});
System.out.println(minHeap.extractRoot()); // 5
```

## Run Demo

```powershell
java -cp out algodat.demo.TreeDemo
```

---

[&larr; Prev: Queue](QUEUE.md) | [Home](../README.md) | [Next: Graph &rarr;](GRAPH.md)
