| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | **[ Sorting ]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Sorting Algorithms (`algodat.sorting`)

Five classic comparison-based sorting algorithms implemented directly on the `algodat.linkedlist.LinkedList` ADT.

---

## Overview

| Class | Strategy | Approach on `LinkedList` |
| :--- | :--- | :--- |
| `BubbleSort` | Exchange | Repeatedly swaps adjacent out-of-order node values until a pass performs no swaps. |
| `SelectionSort` | Selection | Finds the minimum node value in the unsorted suffix and swaps it into position. |
| `InsertionSort` | Insertion | Re-links nodes one by one into a sorted chain, then updates `head` and `tail`. |
| `MergeSort` | Divide & Conquer | Splits list via slow/fast pointers, recursively sorts halves, and merges node links. |
| `QuickSort` | Divide & Conquer | Partitions node values around the starting node pivot and recurses on both ranges. |

---

## API Reference

Every sorting class exposes a single static entry point taking a `LinkedList`:

| Method | Description |
| :--- | :--- |
| `BubbleSort.sort(LinkedList list)` | Sorts integer values in ascending order using Bubble Sort. |
| `SelectionSort.sort(LinkedList list)` | Sorts integer values in ascending order using Selection Sort. |
| `InsertionSort.sort(LinkedList list)` | Sorts integer values in ascending order by relinking nodes. |
| `MergeSort.sort(LinkedList list)` | Sorts integer values in ascending order using top-down Merge Sort. |
| `QuickSort.sort(LinkedList list)` | Sorts integer values in ascending order using Lomuto-style Quick Sort. |

> **Note:** All five sorters assume elements stored in the `LinkedList` are `Integer` (`int`) values and leave empty or single-element lists unchanged.

---

## Complexity & Properties

| Algorithm | Best | Average | Worst | Aux Space | Stable |
| :--- | :---: | :---: | :---: | :---: | :---: |
| `BubbleSort` | `O(n)` | `O(n²)` | `O(n²)` | `O(1)` | Yes |
| `SelectionSort` | `O(n²)` | `O(n²)` | `O(n²)` | `O(1)` | No |
| `InsertionSort` | `O(n)` | `O(n²)` | `O(n²)` | `O(1)` | Yes |
| `MergeSort` | `O(n log n)` | `O(n log n)` | `O(n log n)` | `O(log n)` *(call stack)* | Yes |
| `QuickSort` | `O(n log n)` | `O(n log n)` | `O(n²)` | `O(log n)` *(avg stack)* | No |

---

## Usage Example

```java
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.MergeSort;

LinkedList list = new SinglyLinkedList();
for (int v : new int[]{4, 8, 2, 7, 9, 6, 5, 1, 3}) {
    list.append(v);
}

MergeSort.sort(list);
list.printList(); // 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9
```

## Run Demo

```powershell
java -cp out algodat.demo.SortingDemo
```

---

[&larr; Prev: Linked Lists](LINKED_LIST.md) | [Home](../README.md) | [Next: Stack &rarr;](STACK.md)
