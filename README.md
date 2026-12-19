| **[ Overview ]** | [Linked Lists](docs/LINKED_LIST.md) | [Sorting](docs/SORTING.md) | [Stack](docs/STACK.md) | [Queue](docs/QUEUE.md) | [Tree](docs/TREE.md) | [Graph](docs/GRAPH.md) | [Report](docs/TECHNICAL_REPORT.md) | [MIMSE 2026](docs/MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Algodat — Java Algorithms & Data Structures Library

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Build-Passing-brightgreen)
![Packages](https://img.shields.io/badge/Packages-8-blue)

A clean, modular Java 17 library implementing core Algorithms and Data Structures topics with Abstract Data Types (ADTs), unified package organization (`algodat.*`), runnable demos, and per-module API documentation.

---

## Navigation & Module Index

Use the **tab bar** at the top of any page to switch directly between documentation modules.

| Module | Package | Classes | Documentation | Demo Runner |
| :--- | :--- | :--- | :--- | :--- |
| **Linked Lists** | `algodat.linkedlist` | `LinkedList`, `Node`, `DoubleNode`, `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList`, `Book` | [LINKED_LIST.md](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| **Sorting** | `algodat.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` | [SORTING.md](docs/SORTING.md) | `algodat.demo.SortingDemo` |
| **Stack** | `algodat.stack` | `Stack`, `LinkedStack`, `InfixToPostfix` | [STACK.md](docs/STACK.md) | `algodat.demo.StackDemo` |
| **Queue** | `algodat.queue` | `Queue`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` | [QUEUE.md](docs/QUEUE.md) | `algodat.demo.QueueDemo` |
| **Tree** | `algodat.tree` | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` | [TREE.md](docs/TREE.md) | `algodat.demo.TreeDemo` |
| **Graph** | `algodat.graph` | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` | [GRAPH.md](docs/GRAPH.md) | `algodat.demo.GraphDemo` |
| **OOP Basics** | `algodat.oop` | `Person`, `Student` | — | `algodat.oop.Student` |
| **Demo Suite** | `algodat.demo` | `AllDemos` + 6 per-topic demos | — | `algodat.demo.AllDemos` |
| **Technical Report** | — | Architecture, complexity matrix, testing & evaluation | [TECHNICAL_REPORT.md](docs/TECHNICAL_REPORT.md) | — |
| **MIMSE 2026 Brief Note** | — | Morning keynote sessions report & attendance screenshot | [MIMSE_2026.md](docs/MIMSE_2026.md) · [PDF](docs/MIMSE_2026_Report.pdf) · [DOCX](docs/MIMSE_2026_Report.docx) | — |

---

## Project Structure

```text
Algodat/
├── .gitignore
├── README.md
├── docs/
│   ├── LINKED_LIST.md
│   ├── SORTING.md
│   ├── STACK.md
│   ├── QUEUE.md
│   ├── TREE.md
│   ├── GRAPH.md
│   ├── TECHNICAL_REPORT.md
│   ├── MIMSE_2026.md
│   ├── MIMSE_2026_Report.pdf
│   ├── MIMSE_2026_Report.docx
│   └── assets/
│       └── mimse-2026-attendance.png
└── src/
    └── algodat/
        ├── linkedlist/
        │   ├── LinkedList.java
        │   ├── Node.java
        │   ├── DoubleNode.java
        │   ├── SinglyLinkedList.java
        │   ├── CircularSinglyLinkedList.java
        │   ├── DoublyLinkedList.java
        │   ├── CircularDoublyLinkedList.java
        │   └── Book.java
        ├── sorting/
        │   ├── BubbleSort.java
        │   ├── SelectionSort.java
        │   ├── InsertionSort.java
        │   ├── MergeSort.java
        │   └── QuickSort.java
        ├── stack/
        │   ├── Stack.java
        │   ├── LinkedStack.java
        │   └── InfixToPostfix.java
        ├── queue/
        │   ├── Queue.java
        │   ├── LinkedQueue.java
        │   ├── DoublyLinkedQueue.java
        │   ├── CircularArrayQueue.java
        │   ├── PriorityNode.java
        │   └── PriorityQueue.java
        ├── tree/
        │   ├── TreeNode.java
        │   ├── BinaryTree.java
        │   ├── BinarySearchTree.java
        │   └── HeapTree.java
        ├── graph/
        │   ├── Edge.java
        │   ├── Graph.java
        │   ├── CycleDetection.java
        │   ├── MST.java
        │   └── Dijkstra.java
        ├── oop/
        │   ├── Person.java
        │   └── Student.java
        └── demo/
            ├── LinkedListDemo.java
            ├── SortingDemo.java
            ├── StackDemo.java
            ├── QueueDemo.java
            ├── TreeDemo.java
            ├── GraphDemo.java
            └── AllDemos.java
```

---

## Quick Start

Requires **JDK 17+**. Compiled bytecode goes into `out/` (git-ignored).

### Windows (PowerShell)

```powershell
# 1. Compile all source files into out/
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })

# 2. Run all module demos
java -cp out algodat.demo.AllDemos

# 3. Run an individual demo
java -cp out algodat.demo.GraphDemo

# 4. Package as a reusable JAR
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.TreeDemo
```

### Linux / macOS (Bash)

```bash
# 1. Compile all source files into out/
javac -d out $(find src -name "*.java")

# 2. Run all module demos
java -cp out algodat.demo.AllDemos

# 3. Run an individual demo
java -cp out algodat.demo.GraphDemo

# 4. Package as a reusable JAR
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.TreeDemo
```

---

## Footer Navigation

Home | [Next: Linked Lists &rarr;](docs/LINKED_LIST.md)
