| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | [Sorting](SORTING.md) | **[ Stack ]** | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Stack (`algodat.stack`)

LIFO (Last-In, First-Out) Stack ADT, its linked-list-backed implementation, and an Infix-to-Postfix expression converter built on top of it.

---

## Overview

| Class / Interface | Role | Backing / Algorithm |
| :--- | :--- | :--- |
| `Stack` | ADT interface defining LIFO contract | `push`, `pop`, `peek`, `isEmpty`, `size` |
| `LinkedStack` | Dynamic stack implementation | Composes `algodat.linkedlist.SinglyLinkedList` (`prepend` / `removeFirst`) |
| `InfixToPostfix` | Expression conversion utility | Operator-precedence Shunting-Yard variant using `LinkedStack` |

---

## API Reference

### `Stack` Interface & `LinkedStack`

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `push(Object value)` | `void` | Pushes an element onto the top of the stack. |
| `pop()` | `Object` | Removes and returns the top element (prints message & returns `null` if empty). |
| `peek()` | `Object` | Returns the top element without removing it (`null` if empty). |
| `isEmpty()` | `boolean` | Returns `true` when the stack has no elements. |
| `size()` | `int` | Returns the current element count. |
| `printStack()` | `void` | Prints elements from top to bottom (`LinkedStack`). |

### `InfixToPostfix`

| Method | Return Type | Description |
| :--- | :--- | :--- |
| `derajat(char op)` | `int` | Returns operator precedence: `+`/`-` → `1`, `*`/`/` → `2`, `^` → `3`. |
| `convert(String infix)` | `String` | Converts an infix expression (supports parentheses & spaces) into postfix notation. |

---

## Time & Space Complexity

| Operation | Time | Space |
| :--- | :---: | :---: |
| `push` | `O(1)` | `O(1)` |
| `pop` | `O(1)` | `O(1)` |
| `peek` | `O(1)` | `O(1)` |
| `isEmpty` / `size` | `O(1)` | `O(1)` |
| `InfixToPostfix.convert` | `O(n)` | `O(n)` |

---

## Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;

LinkedStack stack = new LinkedStack();
stack.push("A");
stack.push("B");
System.out.println(stack.peek()); // B
System.out.println(stack.pop());  // B

String postfix = InfixToPostfix.convert("(A + B) * C");
System.out.println(postfix);      // AB+C*
```

## Run Demo

```powershell
java -cp out algodat.demo.StackDemo
```

---

[&larr; Prev: Sorting](SORTING.md) | [Home](../README.md) | [Next: Queue &rarr;](QUEUE.md)
