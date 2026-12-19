package algodat.graph;

public class CycleDetection {
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int VISITED = 2;

    public static boolean hasCycle(Graph graph) {
        return graph.isDirected() ? hasCycleDirected(graph) : hasCycleUndirected(graph);
    }

    private static boolean hasCycleDirected(Graph graph) {
        int v = graph.getVertices();
        int[] state = new int[v];

        for (int i = 0; i < v; i++) {
            if (state[i] == UNVISITED && dfsDirected(graph, i, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsDirected(Graph graph, int current, int[] state) {
        state[current] = VISITING;

        for (Edge edge : graph.getNeighbors(current)) {
            int next = edge.getDestination();
            if (state[next] == VISITING) {
                return true;
            }
            if (state[next] == UNVISITED && dfsDirected(graph, next, state)) {
                return true;
            }
        }

        state[current] = VISITED;
        return false;
    }

    private static boolean hasCycleUndirected(Graph graph) {
        int v = graph.getVertices();
        boolean[] visited = new boolean[v];

        for (int i = 0; i < v; i++) {
            if (!visited[i] && dfsUndirected(graph, i, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsUndirected(Graph graph, int current, int parent, boolean[] visited) {
        visited[current] = true;
        boolean skippedParent = false;

        for (Edge edge : graph.getNeighbors(current)) {
            int next = edge.getDestination();

            // Self-loop is always a cycle
            if (next == current) {
                return true;
            }

            if (!visited[next]) {
                if (dfsUndirected(graph, next, current, visited)) {
                    return true;
                }
            } else if (next == parent && !skippedParent) {
                // Skip only one edge back to parent so parallel edges are still detected as cycles
                skippedParent = true;
            } else {
                return true;
            }
        }
        return false;
    }
}
