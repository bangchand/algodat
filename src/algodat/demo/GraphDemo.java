package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

public class GraphDemo {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Graph Representations (All 4 Combinations)");
        System.out.println("==============================================");
        Graph undirectedUnweighted = new Graph(4, false, false);
        undirectedUnweighted.addEdge(0, 1);
        undirectedUnweighted.addEdge(0, 2);
        undirectedUnweighted.addEdge(1, 3);
        undirectedUnweighted.printGraph();

        System.out.println();
        Graph directedUnweighted = new Graph(4, true, false);
        directedUnweighted.addEdge(0, 1);
        directedUnweighted.addEdge(0, 2);
        directedUnweighted.addEdge(2, 3);
        directedUnweighted.printGraph();

        System.out.println();
        Graph undirectedWeighted = new Graph(4, false, true);
        undirectedWeighted.addEdge(0, 1, 5);
        undirectedWeighted.addEdge(1, 2, 3);
        undirectedWeighted.addEdge(2, 3, 7);
        undirectedWeighted.printGraph();

        System.out.println();
        Graph directedWeighted = new Graph(4, true, true);
        directedWeighted.addEdge(0, 1, 4);
        directedWeighted.addEdge(0, 2, 2);
        directedWeighted.addEdge(2, 1, 1);
        directedWeighted.addEdge(1, 3, 5);
        directedWeighted.printGraph();

        System.out.println("\n==============================================");
        System.out.println("2. Cycle Detection");
        System.out.println("==============================================");
        Graph undirectedWithCycle = new Graph(4, false, false);
        undirectedWithCycle.addEdge(0, 1);
        undirectedWithCycle.addEdge(1, 2);
        undirectedWithCycle.addEdge(2, 0);
        undirectedWithCycle.addEdge(2, 3);
        System.out.println("Undirected graph with cycle    : " + CycleDetection.hasCycle(undirectedWithCycle));

        Graph undirectedWithoutCycle = new Graph(4, false, false);
        undirectedWithoutCycle.addEdge(0, 1);
        undirectedWithoutCycle.addEdge(1, 2);
        undirectedWithoutCycle.addEdge(2, 3);
        System.out.println("Undirected graph without cycle : " + CycleDetection.hasCycle(undirectedWithoutCycle));

        Graph directedWithCycle = new Graph(4, true, false);
        directedWithCycle.addEdge(0, 1);
        directedWithCycle.addEdge(1, 2);
        directedWithCycle.addEdge(2, 0);
        directedWithCycle.addEdge(2, 3);
        System.out.println("Directed graph with cycle      : " + CycleDetection.hasCycle(directedWithCycle));

        Graph directedAcyclic = new Graph(4, true, false);
        directedAcyclic.addEdge(0, 1);
        directedAcyclic.addEdge(0, 2);
        directedAcyclic.addEdge(1, 3);
        directedAcyclic.addEdge(2, 3);
        System.out.println("Directed acyclic graph (DAG)   : " + CycleDetection.hasCycle(directedAcyclic));

        System.out.println("\n==============================================");
        System.out.println("3. Minimum Spanning Tree (Kruskal & Prim)");
        System.out.println("==============================================");
        Graph mstGraph = new Graph(6, false, true);
        mstGraph.addEdge(0, 1, 4);
        mstGraph.addEdge(0, 2, 4);
        mstGraph.addEdge(1, 2, 2);
        mstGraph.addEdge(1, 3, 5);
        mstGraph.addEdge(2, 3, 8);
        mstGraph.addEdge(2, 4, 10);
        mstGraph.addEdge(3, 4, 2);
        mstGraph.addEdge(3, 5, 6);
        mstGraph.addEdge(4, 5, 3);

        List<Edge> kruskalMST = MST.kruskal(mstGraph);
        MST.printMST("Kruskal", kruskalMST);

        System.out.println();
        List<Edge> primMST = MST.prim(mstGraph, 0);
        MST.printMST("Prim (start=0)", primMST);

        System.out.println("\n==============================================");
        System.out.println("4. Shortest Path (Dijkstra)");
        System.out.println("==============================================");
        Graph dijkstraGraph = new Graph(6, true, true);
        dijkstraGraph.addEdge(0, 1, 4);
        dijkstraGraph.addEdge(0, 2, 2);
        dijkstraGraph.addEdge(1, 2, 5);
        dijkstraGraph.addEdge(1, 3, 10);
        dijkstraGraph.addEdge(2, 1, 1);
        dijkstraGraph.addEdge(2, 4, 3);
        dijkstraGraph.addEdge(4, 3, 4);
        dijkstraGraph.addEdge(3, 5, 11);
        dijkstraGraph.addEdge(4, 5, 8);

        Dijkstra.Result result = Dijkstra.shortestPath(dijkstraGraph, 0);
        result.printShortestPaths();
    }
}
