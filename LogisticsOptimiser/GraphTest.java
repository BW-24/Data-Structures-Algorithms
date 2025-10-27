public class GraphTest {
    public static void main(String[] args) {
        Graph graph = new Graph();

        // Add vertices A-H (H is disconnected)
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        graph.addVertex("F");
        graph.addVertex("G");
        graph.addVertex("H"); // disconnected

        // Add edges to form two cycles:
        // Cycle 1: A-B-C-A
        graph.addEdge("A", "B", 10);
        graph.addEdge("B", "C", 12);
        graph.addEdge("C", "A", 9);

        // Cycle 2: D-E-F-G-D
        graph.addEdge("D", "E", 18);
        graph.addEdge("E", "F", 6);
        graph.addEdge("F", "G", 2);
        graph.addEdge("G", "D", 3);

        // Additional edge to connect cycle 1 and cycle 2
        graph.addEdge("C", "D", 4);

        // Display graph as adjacency list and matrix
        /*System.out.println("Graph as adjacency list:");
        graph.displayAsList();

        System.out.println("\nGraph as adjacency matrix:");
        graph.displayEdgeWeights();

        // Check adjacency
        System.out.println("\nIs A adjacent to B? " + graph.isAdjacent("A", "B")); // true
        System.out.println("Is A adjacent to H? " + graph.isAdjacent("A", "H")); // false

        // Perform DFS from A to detect cycles
        /*System.out.println("\nDepth-first search from A (looking for cycles):");
        graph.depthFirstSearch("A");

        // Perform BFS
        System.out.println("\nBreadth-first search:");
        //graph.breadthFirstSearch("F");

        // Remove some edges and vertices and show updates
        //graph.getAdjacent("C").printList();
        /*graph.deleteEdge("C", "D");
        System.out.println("\nAfter deleting edge C-D:");*/
        //graph.displayAsList();

        /*graph.deleteVertex("D");
        System.out.println("\nAfter deleting vertex D:");*/
        /*graph.displayAsList(); */

        graph.shortestPath("F");
            
        // Final matrix and counts
        /*System.out.println();
        graph.displayEdgeWeights();
        System.out.println("\nVertex count: " + graph.getVertexCount());
        System.out.println("Edge count: " + graph.getEdgeCount());*/
    }
}
