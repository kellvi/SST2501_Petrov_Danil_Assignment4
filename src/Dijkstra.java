//task5
import java.util.*;

public class Dijkstra {
    int size;
    String[] nodes;
    int[][] roads;

    public Dijkstra() {
        nodes = new String[]{"Edinburgh", "Stirling", "Kinross", "Perth", "Dundee"};
        size = nodes.length;
        roads = new int[size][size];
        addRoad("Edinburgh", "Stirling", 37);
        addRoad("Edinburgh", "Kinross", 28);
        addRoad("Stirling", "Kinross", 18);
        addRoad("Stirling", "Perth", 35);
        addRoad("Kinross", "Perth", 22);
        addRoad("Kinross", "Dundee", 27);
        addRoad("Perth", "Dundee", 22);
    }
    private int getIndex(String name) {
        for (int i = 0; i < size; i++) {
            if (nodes[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }

    private void addRoad(String from, String to, int dist) {
        int i = getIndex(from);
        int j = getIndex(to);
        roads[i][j] = dist;
        roads[j][i] = dist;
    }
    public void findShortestPath(String startCity, String endCity) {
        int start = getIndex(startCity);
        int end = getIndex(endCity);
        int[] dist = new int[size];
        int[] prev = new int[size];
        boolean[] visited = new boolean[size];

        int inf = Integer.MAX_VALUE / 2;
        for (int i = 0; i < size; i++) {
            dist[i] = inf;
            prev[i] = -1;
        }
        dist[start] = 0;
        System.out.println("Dijkstra from " + startCity + " to " + endCity + "\n");
        for (int step = 0; step < size; step++) {
            int currNode = -1;
            for (int i = 0; i < size; i++) {
                if (!visited[i] && (currNode == -1 || dist[i] < dist[currNode])) {
                    currNode = i;
                }
            }
            visited[currNode] = true;
            System.out.println("Processing: " + nodes[currNode] + " (dist=" + dist[currNode] + ")");

            for (int neighbour = 0; neighbour < size; neighbour++) {
                if (roads[currNode][neighbour] != 0 && !visited[neighbour]) {
                    int newDist = dist[currNode] + roads[currNode][neighbour];
                    if (newDist < dist[neighbour]) {
                        dist[neighbour] = newDist;
                        prev[neighbour] = currNode;
                        System.out.println("Updated " + nodes[neighbour] + "-" + newDist);
                    }
                }
            }
        }
        System.out.println();
        System.out.println("shortest distance from " + startCity + " to " + endCity + ": " + dist[end]);
        List<String> path = new ArrayList<>();
        int cur = end;
        while (cur != -1) {
            path.add(0, nodes[cur]);
            cur = prev[cur];
        }
        System.out.println("Shortest path: " + String.join("-", path));
    }

    public static void main(String[] args) {
        Dijkstra d = new Dijkstra();
        d.findShortestPath("Edinburgh", "Dundee");
    }
}