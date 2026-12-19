| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | **[ Queue ]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Queue (`algodat.queue`)

FIFO (First-In, First-Out) Queue ADT with three standard queue implementations, a sorted-linked-list Priority Queue, and a Palindrome Checker application in `QueueDemo`.

---

## Overview

| Class / Interface | Role | Backing Structure |
| :--- | :--- | :--- |
| `Queue` | ADT interface defining FIFO contract | `enqueue`, `dequeue`, `peek`, `isEmpty`, `size` |
| `LinkedQueue` | Unbounded FIFO queue | Composes `algodat.linkedlist.SinglyLinkedList` |
| `DoublyLinkedQueue` | Unbounded FIFO queue | Composes `algodat.linkedlist.DoublyLinkedList` |
| `CircularArrayQueue` | Fixed-capacity ring-buffer queue | Circular `Object[]` array with modulo indices |
| `PriorityNode` | Node storing value and integer priority | `data`, `priority`, `next` |
| `PriorityQueue` | Min-priority queue (lower number = higher priority) | Sorted singly-linked chain of `PriorityNode` |

---

## API Reference

### `Queue` Interface (`LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`)

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `enqueue(Object value)` | `void` | Adds an element to the rear (`CircularArrayQueue` prints full message if at capacity). |
| `dequeue()` | `Object` | Removes and returns the front element (`null` if empty). |
| `peek()` | `Object` | Returns the front element without removing it (`null` if empty). |
| `isEmpty()` | `boolean` | Returns `true` when empty. |
| `size()` | `int` | Returns the current element count. |
| `printQueue()` | `void` | Prints elements from front to rear. |

### `PriorityQueue`

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `enqueue(Object value, int priority)` | `void` | Inserts element in ascending priority order (lower priority value served first; FIFO for ties). |
| `dequeue()` | `Object` | Removes and returns the highest-priority (lowest numeric key) element. |
| `peek()` | `Object` | Returns the highest-priority element without removing it. |
| `isEmpty()` / `size()` / `printQueue()` | various | Standard inspection and display methods. |

---

## Time & Space Complexity

| Operation | `LinkedQueue` | `DoublyLinkedQueue` | `CircularArrayQueue` | `PriorityQueue` |
| :--- | :---: | :---: | :---: | :---: |
| `enqueue` | `O(1)` | `O(1)` | `O(1)` | `O(n)` |
| `dequeue` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| `peek` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| `isEmpty` / `size` | `O(1)` | `O(1)` | `O(1)` | `O(1)` |
| Capacity | Dynamic | Dynamic | Fixed (`capacity`) | Dynamic |

---

## Usage Example

```java
import algodat.queue.CircularArrayQueue;
import algodat.queue.PriorityQueue;

CircularArrayQueue q = new CircularArrayQueue(4);
q.enqueue('a');
q.enqueue('b');
System.out.println(q.dequeue()); // a

PriorityQueue pq = new PriorityQueue();
pq.enqueue("Normal", 3);
pq.enqueue("Emergency", 1);
System.out.println(pq.dequeue()); // Emergency
```

## Run Demo

```powershell
java -cp out algodat.demo.QueueDemo
```

> `QueueDemo` also demonstrates **Palindrome Checking** using `LinkedQueue` + `LinkedStack`.

---

[&larr; Prev: Stack](STACK.md) | [Home](../README.md) | [Next: Tree &rarr;](TREE.md)
