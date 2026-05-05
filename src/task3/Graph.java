package task3;

import java.util.*;

public class Graph {
    int size;
    Map<String, List<String>> adjList;

    public Graph() {
        adjList = new LinkedHashMap<>();
        size = 0;
    }
    public void addVertex(String v) {
        if (!adjList.containsKey(v)) {
            adjList.put(v, new ArrayList<>());
            size++;
        }
    }
    public void addEdge(String from, String to) {
        adjList.get(from).add(to);
    }
    public List<String> getNeighbours(String v) {
        return adjList.get(v);
    }
    public void printGraph() {
        System.out.println("graph adjacency list:");
        for (String v : adjList.keySet()) {
            System.out.println(v + ": " + adjList.get(v));
        }
        System.out.println();
    }
}