| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[ Report ]** | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Technical Report & Architecture

Final Project technical documentation covering library design, ADT architecture, complexity analysis, testing & evaluation, and packaging.

---

## 1. Library Design & ADT Architecture

The library is organized under the root package `algodat` using clean separation between **Abstract Data Types (ADTs)**, **concrete implementations**, **algorithms**, and **runnable demos**.

### Key Design Principles
* **Abstraction via Interfaces & Abstract Classes:**
  * `algodat.linkedlist.LinkedList` defines the abstract contract for singly-linked lists (`SinglyLinkedList`, `CircularSinglyLinkedList`).
  * `algodat.stack.Stack` and `algodat.queue.Queue` decouple consumers (`InfixToPostfix`, `QueueDemo.isPalindrome`) from concrete storage.
* **Composition & Reuse:**
  * `LinkedStack` composes `SinglyLinkedList` (`prepend` / `removeFirst` in `O(1)`).
  * `LinkedQueue` composes `SinglyLinkedList` (`append` / `removeFirst` in `O(1)`).
  * `DoublyLinkedQueue` composes `DoublyLinkedList` (`append` / `removeFirst` in `O(1)`).
  * `algodat.sorting.*` operates uniformly against the `LinkedList` ADT.
* **Encapsulation & Safety:**
  * `Graph` validates vertex indices, enforces strict `addEdge` overloads matching its `weighted` flag, and exposes unmodifiable lists for edges and neighbors.
  * `Dijkstra` rejects negative edge weights; `MST` rejects directed graphs.
  * `BinarySearchTree` and `HeapTree` throw explicit `IllegalStateException` on empty root/min/max queries.

### Package Dependency Diagram

```mermaid
flowchart TD
    DEMO["algodat.demo (AllDemos + 6 Topic Demos)"]
    SORT["algodat.sorting (5 Algorithms)"]
    STACK["algodat.stack (Stack ADT, LinkedStack, InfixToPostfix)"]
    QUEUE["algodat.queue (Queue ADT, 4 Implementations)"]
    LL["algodat.linkedlist (ADT + 4 Variants)"]
    TREE["algodat.tree (BinaryTree, BST, HeapTree)"]
    GRAPH["algodat.graph (Graph, CycleDetection, MST, Dijkstra)"]
    OOP["algodat.oop (Person, Student)"]

    DEMO --> LL
    DEMO --> SORT
    DEMO --> STACK
    DEMO --> QUEUE
    DEMO --> TREE
    DEMO --> GRAPH
    SORT --> LL
    STACK --> LL
    QUEUE --> LL
    DEMO -.-> OOP
```

---

## 2. Complexity Summary Matrix

| Category | Structure / Algorithm | Core Operation Time | Worst-Case Time | Extra Space |
| :--- | :--- | :---: | :---: | :---: |
| Linked List | `SinglyLinkedList` | `prepend`/`append`/`removeFirst`: `O(1)` | `removeLast`/`get`: `O(n)` | `O(n)` |
| Linked List | `CircularSinglyLinkedList` | `prepend`/`append`/`removeFirst`: `O(1)` | `removeLast`/`get`: `O(n)` | `O(n)` |
| Linked List | `DoublyLinkedList` | Both ends add/remove: `O(1)` | `get`/`insert`/`remove`: `O(n)` | `O(n)` |
| Linked List | `CircularDoublyLinkedList` | Both ends add/remove: `O(1)` | `get`/`insert`/`remove`: `O(n)` | `O(n)` |
| Sorting | `BubbleSort` | Best: `O(n)` | `O(n²)` | `O(1)` |
| Sorting | `SelectionSort` | Best: `O(n²)` | `O(n²)` | `O(1)` |
| Sorting | `InsertionSort` | Best: `O(n)` | `O(n²)` | `O(1)` |
| Sorting | `MergeSort` | Avg: `O(n log n)` | `O(n log n)` | `O(log n)` |
| Sorting | `QuickSort` | Avg: `O(n log n)` | `O(n²)` | `O(log n)` |
| Stack | `LinkedStack` | `push`/`pop`/`peek`: `O(1)` | `O(1)` | `O(n)` |
| Stack | `InfixToPostfix` | Convert: `O(n)` | `O(n)` | `O(n)` |
| Queue | `LinkedQueue` / `DoublyLinkedQueue` | `enqueue`/`dequeue`/`peek`: `O(1)` | `O(1)` | `O(n)` |
| Queue | `CircularArrayQueue` | `enqueue`/`dequeue`/`peek`: `O(1)` | `O(1)` | `O(capacity)` |
| Queue | `PriorityQueue` | `enqueue`: `O(n)`, `dequeue`: `O(1)` | `O(n)` | `O(n)` |
| Tree | `BinaryTree` | `insert`: `O(n)`, Traversals: `O(n)` | `O(n)` | `O(n)` |
| Tree | `BinarySearchTree` | Avg `insert`/`search`/`delete`: `O(log n)` | `O(n)` | `O(h)` |
| Tree | `HeapTree` (Min/Max) | `insert`/`extract`: `O(log n)`, `buildHeap`: `O(n)` | `O(log n)` | `O(n)` |
| Graph | `CycleDetection` | `hasCycle`: `O(V + E)` | `O(V + E)` | `O(V)` |
| Graph | `MST.kruskal` | `O(E log E)` | `O(E log E)` | `O(V + E)` |
| Graph | `MST.prim` | `O(E log V)` | `O(E log V)` | `O(V + E)` |
| Graph | `Dijkstra.shortestPath` | `O((V + E) log V)` | `O((V + E) log V)` | `O(V + E)` |

---

## 3. Testing & Evaluation

All modules were compiled with **OpenJDK 17 (`javac -d out`)** with zero errors or warnings and verified end-to-end via `algodat.demo.AllDemos`.

| Module | Verified Test Cases & Edge Cases | Result |
| :--- | :--- | :---: |
| **Linked Lists** | `append`, `prepend`, `insert`, `get`, `set`, `remove`, `removeFirst`, `removeLast`, `printReverse`, circular invariants (`tail.next == head`, `head.prev == tail`), emptying to `isEmpty() == true` | Pass |
| **Sorting** | Unsorted input `{4, 8, 2, 7, 9, 6, 5, 1, 3}` sorted by all 5 algorithms → `1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9` | Pass |
| **Stack** | LIFO `push`/`peek`/`pop` ordering; `InfixToPostfix` with operator precedence & parentheses | Pass |
| **Queue** | FIFO ordering (`LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue` wrap-around & full guard), `PriorityQueue` priority ordering, Palindrome checker (`"kasur rusak"`, `"katak"`, `"algodat"`) | Pass |
| **Tree** | `BinaryTree` level-order insert & 4 traversals; Max/Min `HeapTree` (`insert`, `buildHeap`, `extractRoot`); `BinarySearchTree` (`min`, `max`, `search`, 4 traversals, delete leaf `20`, one-child `30`, two-children root `50`) | Pass |
| **Graph** | All 4 graph combinations (directed/undirected, weighted/unweighted); `CycleDetection` on cyclic & acyclic directed/undirected graphs (`true`, `false`, `true`, `false`); Kruskal & Prim MST both yielding total weight `16`; Dijkstra shortest distances (`0, 3, 2, 9, 5, 13`) and paths from vertex `0` | Pass |
| **OOP** | `algodat.oop.Student` inheritance and `greet()` execution | Pass |

---

## 4. Packaging & Distribution

* All source files live under `src/algodat/<package>/` (40 `.java` files across 8 packages).
* Compiled artifacts reside strictly in `out/` and are excluded from version control via `.gitignore` (`*.class`, `out/`, `*.jar`).
* The entire library can be compiled and packaged into a single JAR:

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

[&larr; Prev: Graph](GRAPH.md) | [Home](../README.md) | [Next: MIMSE 2026 &rarr;](MIMSE_2026.md)
