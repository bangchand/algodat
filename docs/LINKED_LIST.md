| [Overview](../README.md) | **[ Linked Lists ]** | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Linked Lists (`algodat.linkedlist`)

Implementations of all four core linked list variants built around clean node abstractions and the `LinkedList` Abstract Data Type (ADT).

---

## Overview

| Class | Role | Pointer Structure |
| :--- | :--- | :--- |
| `LinkedList` | Abstract base class (ADT) for singly-linked lists | `head`, `tail`, `length` |
| `Node` | Single-link node | `value`, `next` |
| `DoubleNode` | Bidirectional node | `value`, `prev`, `next` |
| `SinglyLinkedList` | Linear singly linked list (extends `LinkedList`) | `head -> ... -> tail -> null` |
| `CircularSinglyLinkedList` | Circular singly linked list (extends `LinkedList`) | `tail.next == head` |
| `DoublyLinkedList` | Linear doubly linked list | `null <- head <-> ... <-> tail -> null` |
| `CircularDoublyLinkedList` | Circular doubly linked list | `tail.next == head` and `head.prev == tail` |
| `Book` | Sample entity class used in `LinkedListDemo` | `title`, `page` |

---

## API Reference

### Shared List Operations

Available on `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, and `CircularDoublyLinkedList`:

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `append(Object value)` | `void` | Inserts a new element at the tail. |
| `prepend(Object value)` | `void` | Inserts a new element at the head. |
| `insert(int index, Object value)` | `boolean` | Inserts at index `0..length`; returns `false` if out of bounds. |
| `removeFirst()` | `Node` / `DoubleNode` | Removes and returns the head node (or `null` if empty). |
| `removeLast()` | `Node` / `DoubleNode` | Removes and returns the tail node (or `null` if empty). |
| `remove(int index)` | `Node` / `DoubleNode` | Removes and returns the node at `index` (or `null` if invalid). |
| `get(int index)` | `Node` / `DoubleNode` | Returns the node at `index` (bidirectional lookup for doubly lists). |
| `set(int index, Object value)` | `boolean` | Updates the value at `index`; returns `false` if out of bounds. |
| `getHead()` / `getTail()` | `Node` / `DoubleNode` | Returns the head or tail node reference. |
| `setHead(Node)` / `setTail(Node)` | `void` | Updates head/tail (`LinkedList` only, used by `algodat.sorting`). |
| `getLength()` | `int` | Returns the number of elements. |
| `isEmpty()` | `boolean` | Returns `true` when `length == 0`. |
| `printList()` | `void` | Prints elements from head to tail (shows wrap-around for circular lists). |
| `printReverse()` | `void` | Prints elements from tail to head (`DoublyLinkedList` & `CircularDoublyLinkedList`). |

---

## Time & Space Complexity

| Operation | Singly | Circular Singly | Doubly | Circular Doubly |
| :--- | :---: | :---: | :---: | :---: |
| `prepend` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| `append` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| `removeFirst` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| `removeLast` | `O(n)` | `O(n)` | `O(1)` | `O(1)` |
| `get(index)` | `O(n)` | `O(n)` | `O(n)` *(≤ n/2 steps)* | `O(n)` *(≤ n/2 steps)* |
| `insert(index, val)` | `O(n)` | `O(n)` | `O(n)` *(≤ n/2 steps)* | `O(n)` *(≤ n/2 steps)* |
| `remove(index)` | `O(n)` | `O(n)` | `O(n)` *(≤ n/2 steps)* | `O(n)` *(≤ n/2 steps)* |
| `printList` / `printReverse` | `O(n)` / — | `O(n)` / — | `O(n)` / `O(n)` | `O(n)` / `O(n)` |
| Extra Space per Node | 1 pointer | 1 pointer | 2 pointers | 2 pointers |

---

## Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.DoublyLinkedList;

DoublyLinkedList dll = new DoublyLinkedList();
dll.append("B");
dll.prepend("A");
dll.insert(2, "C");
dll.printList();     // [ A B C ]
dll.printReverse();  // [ C B A ]

CircularDoublyLinkedList cdll = new CircularDoublyLinkedList("B");
cdll.prepend("A");
cdll.append("C");
// Invariant: cdll.getTail().getNext() == cdll.getHead() && cdll.getHead().getPrev() == cdll.getTail()
cdll.printList();    // A <-> B <-> C <-> (head: A)
```

## Run Demo

```powershell
java -cp out algodat.demo.LinkedListDemo
```

---

[&larr; Prev: Overview](../README.md) | [Home](../README.md) | [Next: Sorting &rarr;](SORTING.md)
