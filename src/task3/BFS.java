package task3;

import java.util.*;

public class BFS {
    public void startBFS(Graph g, String startNode) {
        System.out.println("task3.BFS: " + startNode);
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        List<String> visitOrder = new ArrayList<>();
        visited.add(startNode);
        queue.add(startNode);
        while (!queue.isEmpty()) {
            String node = queue.poll();
            visitOrder.add(node);
            System.out.println("visiting: " + node);
            for (String neighbour : g.getNeighbours(node)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }
        System.out.println("BFS" + visitOrder);
        System.out.println();
    }
}