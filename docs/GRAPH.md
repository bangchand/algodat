| [Overview](../README.md) | [Linked Lists](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | **[ Graph ]** | [Report](TECHNICAL_REPORT.md) | [MIMSE 2026](MIMSE_2026.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Graph (`algodat.graph`)

Adjacency-list graph library supporting all four graph types (**directed / undirected** × **weighted / unweighted**), cycle detection, Minimum Spanning Tree (**Kruskal** & **Prim**), and shortest paths (**Dijkstra**).

---

## Overview

| Class | Role | Key Algorithm / Data Structure |
| :--- | :--- | :--- |
| `Edge` | Weighted edge record (`Comparable<Edge>`) | `source`, `destination`, `weight` |
| `Graph` | Unified graph representation | Adjacency list + unique edge list; enforces valid `addEdge` overload |
| `CycleDetection` | Cycle checker | 3-state DFS (directed) & parent-tracking DFS with self-loop / parallel-edge support (undirected) |
| `MST` | Minimum Spanning Tree algorithms | **Kruskal** (internal Disjoint Set w/ path compression & union by rank) and **Prim** (min-heap PQ) |
| `Dijkstra` | Single-source shortest paths | Priority queue relaxation with negative-weight guard and path reconstruction |

---

## API Reference

### `Graph`
* `Graph(int vertices, boolean directed, boolean weighted)`
* `addEdge(int source, int destination)` — for unweighted graphs (`IllegalStateException` if weighted).
* `addEdge(int source, int destination, int weight)` — for weighted graphs (`IllegalStateException` if unweighted).
* `getVertices()`, `isDirected()`, `isWeighted()`, `getNeighbors(int v)`, `getAllEdges()`, `printGraph()`.

### `CycleDetection`
* `CycleDetection.hasCycle(Graph graph)` — returns `true` if a cycle exists in the directed or undirected graph.

### `MST`
* `MST.kruskal(Graph graph)` — returns `List<Edge>` forming the MST (requires undirected graph).
* `MST.prim(Graph graph, int startVertex)` — returns `List<Edge>` growing from `startVertex` (requires undirected graph).
* `MST.printMST(String algorithmName, List<Edge> mstEdges)` — prints selected edges and total weight.

### `Dijkstra`
* `Dijkstra.shortestPath(Graph graph, int source)` — returns `Dijkstra.Result` (throws `IllegalArgumentException` on negative edge weights).
* `Result.getDistance(int target)` — shortest distance (`Integer.MAX_VALUE` if unreachable).
* `Result.getPath(int target)` — reconstructed `List<Integer>` from `source` to `target` (empty if unreachable).
* `Result.printShortestPaths()` — prints distances and paths to all vertices.

---

## Time & Space Complexity

| Algorithm / Operation | Time Complexity | Space Complexity | Notes |
| :--- | :---: | :---: | :--- |
| `Graph.addEdge` | `O(1)` | `O(1)` | Undirected stores 1 edge in `edges` & 2 entries in `adjacencyList` (1 for self-loop). |
| `CycleDetection.hasCycle` | `O(V + E)` | `O(V)` | Handles disconnected components automatically. |
| `MST.kruskal` | `O(E log E)` | `O(V + E)` | Disjoint Set `find`/`union` is `O(α(V))` amortized. |
| `MST.prim` | `O(E log V)` | `O(V + E)` | Lazy deletion via `visited[]` check on PQ poll. |
| `Dijkstra.shortestPath` | `O((V + E) log V)` | `O(V + E)` | Non-negative weights only; skips stale PQ entries. |

---

## Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Graph;
import algodat.graph.MST;

Graph g = new Graph(4, false, true);
g.addEdge(0, 1, 4);
g.addEdge(1, 2, 2);
g.addEdge(2, 0, 5);
g.addEdge(2, 3, 1);

boolean hasCycle = CycleDetection.hasCycle(g); // true
MST.printMST("Kruskal", MST.kruskal(g));       // edges total = 7
MST.printMST("Prim", MST.prim(g, 0));          // edges total = 7
Dijkstra.shortestPath(g, 0).printShortestPaths();
```

## Run Demo

```powershell
java -cp out algodat.demo.GraphDemo
```

---

[&larr; Prev: Tree](TREE.md) | [Home](../README.md) | [Next: Report &rarr;](TECHNICAL_REPORT.md)
