package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Graph {
    private final int vertices;
    private final boolean directed;
    private final boolean weighted;
    private final List<List<Edge>> adjacencyList;
    private final List<Edge> edges;

    public Graph(int vertices, boolean directed, boolean weighted) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Number of vertices must be positive.");
        }
        this.vertices = vertices;
        this.directed = directed;
        this.weighted = weighted;
        this.adjacencyList = new ArrayList<>(vertices);
        this.edges = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= this.vertices) {
            throw new IllegalArgumentException("Vertex out of range: " + v + " (valid: 0.." + (this.vertices - 1) + ")");
        }
    }

    /**
     * Adds an edge to an unweighted graph (internal weight defaults to 1).
     */
    public void addEdge(int source, int destination) {
        validateVertex(source);
        validateVertex(destination);
        if (this.weighted) {
            throw new IllegalStateException("Weighted graph requires a weight. Use addEdge(source, destination, weight).");
        }

        Edge edge = new Edge(source, destination, 1);
        this.adjacencyList.get(source).add(edge);
        this.edges.add(edge);

        if (!this.directed && source != destination) {
            this.adjacencyList.get(destination).add(new Edge(destination, source, 1));
        }
    }

    /**
     * Adds an edge with a specified weight to a weighted graph.
     */
    public void addEdge(int source, int destination, int weight) {
        validateVertex(source);
        validateVertex(destination);
        if (!this.weighted) {
            throw new IllegalStateException("Unweighted graph does not accept weights. Use addEdge(source, destination).");
        }

        Edge edge = new Edge(source, destination, weight);
        this.adjacencyList.get(source).add(edge);
        this.edges.add(edge);

        if (!this.directed && source != destination) {
            this.adjacencyList.get(destination).add(new Edge(destination, source, weight));
        }
    }

    public int getVertices() {
        return this.vertices;
    }

    public boolean isDirected() {
        return this.directed;
    }

    public boolean isWeighted() {
        return this.weighted;
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(this.adjacencyList.get(vertex));
    }

    public List<Edge> getAllEdges() {
        return Collections.unmodifiableList(this.edges);
    }

    public void printGraph() {
        String dirLabel = this.directed ? "Directed" : "Undirected";
        String weightLabel = this.weighted ? "Weighted" : "Unweighted";
        System.out.println(dirLabel + ", " + weightLabel + " Graph (V=" + this.vertices + ", E=" + this.edges.size() + "):");

        for (int i = 0; i < this.vertices; i++) {
            System.out.print("  " + i + " -> ");
            List<Edge> neighbors = this.adjacencyList.get(i);
            if (neighbors.isEmpty()) {
                System.out.println("(none)");
                continue;
            }
            for (int j = 0; j < neighbors.size(); j++) {
                Edge e = neighbors.get(j);
                if (this.weighted) {
                    System.out.print(e.getDestination() + "(w=" + e.getWeight() + ")");
                } else {
                    System.out.print(e.getDestination());
                }
                if (j < neighbors.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}
