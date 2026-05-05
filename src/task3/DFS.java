package task3;

import java.util.*;

public class DFS {
    Set<String> visited;
    List<String> visitOrder;

    public DFS() {
        visited = new HashSet<>();
        visitOrder = new ArrayList<>();
    }

    public void startDFS(Graph g, String startNode) {
        System.out.println(startNode);
        dfs(g, startNode);
        System.out.println(visitOrder);
        System.out.println();
    }
    private void dfs(Graph g, String node) {
        visited.add(node);
        visitOrder.add(node);
        System.out.println(node);
        for (String neighbour : g.getNeighbours(node)) {
            if (!visited.contains(neighbour)) {
                dfs(g, neighbour);
            }
        }
    }
}