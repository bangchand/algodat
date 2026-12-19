package algodat.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    public static class Result {
        private final int source;
        private final int[] distances;
        private final int[] parents;

        public Result(int source, int[] distances, int[] parents) {
            this.source = source;
            this.distances = distances;
            this.parents = parents;
        }

        public int getDistance(int target) {
            if (target < 0 || target >= this.distances.length) {
                throw new IllegalArgumentException("Vertex out of range: " + target);
            }
            return this.distances[target];
        }

        public List<Integer> getPath(int target) {
            if (target < 0 || target >= this.distances.length) {
                throw new IllegalArgumentException("Vertex out of range: " + target);
            }
            if (this.distances[target] == Integer.MAX_VALUE) {
                return Collections.emptyList();
            }

            List<Integer> path = new ArrayList<>();
            for (int current = target; current != -1; current = this.parents[current]) {
                path.add(current);
            }
            Collections.reverse(path);
            return path;
        }

        public void printShortestPaths() {
            System.out.println("Dijkstra Shortest Paths from vertex " + this.source + ":");
            for (int v = 0; v < this.distances.length; v++) {
                if (this.distances[v] == Integer.MAX_VALUE) {
                    System.out.println("  " + this.source + " -> " + v + " : UNREACHABLE");
                } else {
                    System.out.println("  " + this.source + " -> " + v
                            + " : distance = " + this.distances[v]
                            + ", path = " + getPath(v));
                }
            }
        }
    }

    public static Result shortestPath(Graph graph, int source) {
        int v = graph.getVertices();
        if (source < 0 || source >= v) {
            throw new IllegalArgumentException("Source vertex out of range: " + source);
        }

        for (Edge edge : graph.getAllEdges()) {
            if (edge.getWeight() < 0) {
                throw new IllegalArgumentException("Dijkstra's algorithm does not support negative edge weights.");
            }
        }

        int[] dist = new int[v];
        int[] parent = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int currDist = current[1];

            if (currDist > dist[u]) {
                continue;
            }

            for (Edge edge : graph.getNeighbors(u)) {
                int next = edge.getDestination();
                int weight = edge.getWeight();

                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[next]) {
                    dist[next] = dist[u] + weight;
                    parent[next] = u;
                    pq.offer(new int[]{next, dist[next]});
                }
            }
        }

        return new Result(source, dist, parent);
    }
}
