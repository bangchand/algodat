package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class MST {
    private static class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            for (int i = 0; i < n; i++) {
                this.parent[i] = i;
                this.rank[i] = 0;
            }
        }

        int find(int x) {
            if (this.parent[x] != x) {
                this.parent[x] = find(this.parent[x]);
            }
            return this.parent[x];
        }

        boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) {
                return false;
            }

            if (this.rank[rootX] < this.rank[rootY]) {
                this.parent[rootX] = rootY;
            } else if (this.rank[rootX] > this.rank[rootY]) {
                this.parent[rootY] = rootX;
            } else {
                this.parent[rootY] = rootX;
                this.rank[rootX]++;
            }
            return true;
        }
    }

    public static List<Edge> kruskal(Graph graph) {
        if (graph.isDirected()) {
            throw new IllegalArgumentException("MST requires an undirected graph.");
        }

        int v = graph.getVertices();
        List<Edge> sortedEdges = new ArrayList<>(graph.getAllEdges());
        Collections.sort(sortedEdges);

        DisjointSet dsu = new DisjointSet(v);
        List<Edge> result = new ArrayList<>();

        for (Edge edge : sortedEdges) {
            if (edge.getSource() == edge.getDestination()) {
                continue;
            }
            if (dsu.union(edge.getSource(), edge.getDestination())) {
                result.add(edge);
                if (result.size() == v - 1) {
                    break;
                }
            }
        }
        return result;
    }

    public static List<Edge> prim(Graph graph, int startVertex) {
        if (graph.isDirected()) {
            throw new IllegalArgumentException("MST requires an undirected graph.");
        }
        int v = graph.getVertices();
        if (startVertex < 0 || startVertex >= v) {
            throw new IllegalArgumentException("Start vertex out of range: " + startVertex);
        }

        boolean[] visited = new boolean[v];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        List<Edge> result = new ArrayList<>();

        visited[startVertex] = true;
        for (Edge edge : graph.getNeighbors(startVertex)) {
            if (!visited[edge.getDestination()]) {
                pq.offer(edge);
            }
        }

        while (!pq.isEmpty() && result.size() < v - 1) {
            Edge edge = pq.poll();
            int dest = edge.getDestination();
            if (visited[dest]) {
                continue;
            }

            visited[dest] = true;
            result.add(edge);

            for (Edge next : graph.getNeighbors(dest)) {
                if (!visited[next.getDestination()]) {
                    pq.offer(next);
                }
            }
        }
        return result;
    }

    public static void printMST(String algorithmName, List<Edge> mstEdges) {
        System.out.println(algorithmName + " MST:");
        int totalWeight = 0;
        for (Edge edge : mstEdges) {
            System.out.println("  " + edge.getSource() + " -- " + edge.getDestination() + " (weight: " + edge.getWeight() + ")");
            totalWeight += edge.getWeight();
        }
        System.out.println("  Total Weight: " + totalWeight);
    }
}
