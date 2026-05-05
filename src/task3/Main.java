package task3;

public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();
        g.addVertex("A");
        g.addVertex("B");
        g.addVertex("C");
        g.addVertex("D");
        g.addVertex("E");
        g.addVertex("F");
        g.addVertex("G");

        //A:C B D
        g.addEdge("A", "C");
        g.addEdge("A", "B");
        g.addEdge("A", "D");

        //B:A C E G
        g.addEdge("B", "A");
        g.addEdge("B", "C");
        g.addEdge("B", "E");
        g.addEdge("B", "G");

        //C:A B D
        g.addEdge("C", "A");
        g.addEdge("C", "B");
        g.addEdge("C", "D");

        //D:C A
        g.addEdge("D", "C");
        g.addEdge("D", "A");

        //E:G F B
        g.addEdge("E", "G");
        g.addEdge("E", "F");
        g.addEdge("E", "B");

        //F:G E
        g.addEdge("F", "G");
        g.addEdge("F", "E");

        //G:F B
        g.addEdge("G", "F");
        g.addEdge("G", "B");

        g.printGraph();
        DFS dfsSearch = new DFS();
        dfsSearch.startDFS(g, "A");
        BFS bfsSearch = new BFS();
        bfsSearch.startBFS(g, "A");
    }
}