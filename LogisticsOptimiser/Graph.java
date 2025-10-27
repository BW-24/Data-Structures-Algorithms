/*Author: Ben Wilkosz
 * Class: Graph
 * graph class using adjacency list, weighted and undirected, nodes and adjacency list stored in linked list. 
 */

public class Graph
{
    public static class GraphVertex
    {
        //class fields
        String label;
        boolean visited;
        LinkedList adjacencyList;

        //vertex constructor
        public GraphVertex(String pLabel)
        {
            label = pLabel;
            visited = false;
            adjacencyList = new LinkedList();
        }

        //getter
        public String getLabel() { return label; }
        public boolean getVisited() { return visited; }
        
        //setters
        public void setLabel(String plabel)  { label = plabel; }
        public void setVisited(boolean pVisited) { visited = pVisited; }

        //accessors
        public LinkedList getAdjacencyList() { return adjacencyList; }
    }

    public static final int SIZE = 20;

    //class fields
    int[][] matrix;
    LinkedList verticies;

    //Constructor
    public Graph()
    {
        matrix = new int[SIZE][SIZE]; //adjacency matrix
        verticies = new LinkedList(); //list of nodes
    }

    //Mutators
    public void addVertex(String label) 
    {
        if(verticies.inList(label) == true)
            throw new IllegalArgumentException("Label already exists" + label); 
        else
        {
            GraphVertex newVertex = new GraphVertex(label); //create new vertex
            verticies.insertLast(newVertex); //instert it into linked list
        }
            
    }

    public void addEdge(String label1, String label2, int travelTime)
    {
        if(verticies.inList(label1) == true && verticies.inList(label2) == true)
        {
            int label1Index = verticies.nodeIndex(label1);
            int label2Index = verticies.nodeIndex(label2);

            matrix[label1Index][label2Index] = travelTime;
            matrix[label2Index][label1Index] = travelTime;

            //Update adjacent list for both verticies
            LinkedList.ListNode node1 = verticies.find(label1); //find in verticies list - returns the list node 
            LinkedList.ListNode node2 = verticies.find(label2);

            node1.vertex.adjacencyList.insertLast(node2.vertex); //extract vertex from node, add to each others adjacency lists
            node2.vertex.adjacencyList.insertLast(node1.vertex);
        }
        else
        {
            throw new IllegalArgumentException("One or both verticies not found in graph" + " " + label1 +  "," + label2);
        }
    }

    public void deleteVertex(String label)
    {
        if(verticies.inList(label) == false)
            throw new IllegalArgumentException("Label not found: " + label); 
        else
        {
            int index = verticies.nodeIndex(label);

            for (int i = 0; i < SIZE; i++) //remove edges
            {
                if (matrix[index][i] > 0) 
                {
                    matrix[index][i] = 0;
                    matrix[i][index] = 0;
                }
            }
            //labels.findRemove(label); //remove label
            Object removed = verticies.findRemove(label);
            System.out.println("Removed vertex: " + removed);
        }
    }
    
    public void deleteEdge(String label1, String label2)
    {
        if (label1 == null || label2 == null) 
        {
            throw new IllegalArgumentException("Vertex labels cannot be null");
        }

        if(verticies.inList(label1) == true && verticies.inList(label2) == true)
        {
            int label1Index = verticies.nodeIndex(label1);
            int label2Index = verticies.nodeIndex(label2);
            if(matrix[label1Index][label2Index] > 0) 
            {
                matrix[label1Index][label2Index] = 0;
                matrix[label2Index][label1Index] = 0;

                //Update adjacent list for both verticies
                LinkedList.ListNode node1 = verticies.find(label1); //find in verticies list - returns the list node 
                LinkedList.ListNode node2 = verticies.find(label2);
                //Update adjacent list for both verticies
                node1.vertex.adjacencyList.findRemove(node2.vertex.getLabel()); //remove corresponding verticies from each othe adjacency list 
                node2.vertex.adjacencyList.findRemove(node1.vertex.getLabel());
            }    
        }
        else
        {
            throw new IllegalArgumentException("Vertex(s) do not exist in graph");
        }
    }

    //Accessors
    public boolean hasVertex(String label)
    {
        if(verticies.inList(label))
            return true;
        else
            return false;
    }

    public int getVertexCount()
    {
        return verticies.nodeCount();
    }

    public int getEdgeCount()
    {
        int edgeCount = 0;

        for(int i = 0; i < getVertexCount(); i++)
        {
            for(int j = 0; j < getVertexCount(); j++)
            {
                if(matrix[i][j] != 0)
                {
                    edgeCount++;
                }
            }
        }
        return edgeCount / 2; //avoid duplicate counts (B-C) & (C-B) for example
    }

    public boolean isAdjacent(String label1, String label2)
    {
        int label1Index = verticies.nodeIndex(label1); //get correct index for table
        int label2Index = verticies.nodeIndex(label2);

        if(matrix[label1Index][label2Index] >= 1 && matrix[label2Index][label1Index] >= 1)//if value on matrix >=1 will be adjacent
        {
            return true;
        }
        return false; 
    }

    public LinkedList getAdjacent(String label)
    {
        LinkedList adjacentList = new LinkedList();
        LinkedList.ListNode currNode = verticies.getHead(); //get head node
        int labelIndex = verticies.nodeIndex(label); //get imported label index

        if(verticies.inList(label) == true)
        {
            while(currNode != null)
            {
                int currentIndex = verticies.nodeIndex(currNode.vertex.getLabel());
                
                if(matrix[labelIndex][currentIndex] >= 1) //Insert into list if adjacent
                {
                    adjacentList.insertFirst(currNode.vertex);
                }
                currNode = currNode.getNext();
            }
        }
        else
        {
            throw new IllegalArgumentException("Vertex does not exist in graph" + label);
        }
        return adjacentList;
    }

    public void displayAsList()
    {
        LinkedList.ListNode currNode = verticies.getHead();

        while(currNode != null)
        {
            System.out.println("Vertex: " + currNode.vertex.getLabel()); //Print label
            LinkedList adjacencyList = getAdjacent((String)currNode.vertex.getLabel());

            LinkedList.ListNode adjCurrNode = adjacencyList.getHead();
            while(adjCurrNode != null) //Print adjacency list
            {
                System.out.print((String)adjCurrNode.vertex.getLabel() + " ");
                adjCurrNode = adjCurrNode.getNext();
            }
            System.out.println();
            currNode = currNode.getNext();
        }
    }

    public void displayEdgeWeights()
    {
        LinkedList.ListNode rowLabelCursor = verticies.getHead();
        LinkedList.ListNode colLabelCursor = verticies.getHead();

        System.out.print("   ");
        while(rowLabelCursor != null) //print row labels
        {
            System.out.print(rowLabelCursor.vertex.getLabel() + "  ");
            rowLabelCursor = rowLabelCursor.getNext();
        }
        System.out.println();

        for(int i = 0; i < getVertexCount(); i++)
        {
            while(colLabelCursor != null) //print col labels
            {
                System.out.print(colLabelCursor.vertex.getLabel() + "  ");
                colLabelCursor = colLabelCursor.getNext();
                break;
            }
            for(int j = 0; j < getVertexCount(); j++)
            {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public void depthFirstSearch(String startHubLabel) 
    {  
        Stack S = new Stack();
        LinkedList.ListNode v, w, adjNode;
        LinkedList adjList;
        
        verticies.sortList(); //sort list in alphabetical order

        LinkedList.ListNode currClearVisited = verticies.getHead();
        //Iterate through list and clear visited
        while(currClearVisited != null)
        {
            currClearVisited.vertex.setVisited(false);
            currClearVisited = currClearVisited.getNext();
        }

        v = verticies.find(startHubLabel); //find starting node in list
        S.push(v);
        v.vertex.setVisited(true);

        while(!S.isEmpty())
        {
            v = (LinkedList.ListNode) S.pop();

            adjList = getAdjacent((String)v.vertex.getLabel());
            adjList.sortList();
            adjNode = adjList.getHead();

            while (adjNode != null) 
            {
                w = verticies.find((String) adjNode.vertex.getLabel());
                if (w != null && !w.vertex.getVisited()) //while adjacent isnt null and hasnt been visited
                {
                    w.vertex.setVisited(true);
                    w.setParent(v); //set parent adjacent node
                    S.push(w); //Push onto stack 
                    //System.out.println("(" + (String) v.getLabel() + "," + (String) w.getLabel() + ")"); //print edge
                }
                else if(w.vertex.getVisited() && w != v.getParent()) //else if adjacent node has been visited and is not current nodes parent (is a cycle) and end node label == startHub label
                {
                    if (startHubLabel.equals((String)w.vertex.getLabel())) 
                    {
                        System.out.print("Cycle detected: ");
                        printCycle(v, w);
                        System.out.println();
                    }
                }
                adjNode = adjNode.getNext();
            }
        }
    }

    public void printCycle(LinkedList.ListNode startNode, LinkedList.ListNode endNode)
    {
        LinkedList.ListNode cursor;
        cursor = startNode;
        while(cursor != null && cursor != endNode)
        {
            System.out.print(cursor.vertex.getLabel() + " - ");
            cursor = cursor.getParent();
        }

        if(cursor == endNode)
        {
            System.out.print(endNode.vertex.getLabel());
        }
    }
    //Note - BFS/DFS implementations are taken from pseudocode in pracs and modified
    public void breadthFirstSearch(String startHubLabel) 
    {
        ShuffleQueue Q = new ShuffleQueue();
        ShuffleQueue depthLevelQueue = new ShuffleQueue();
        LinkedList.ListNode v, w, adjNode;
        LinkedList adjList;

        verticies.sortList();

        LinkedList.ListNode currClearVisited = verticies.getHead();
        //Iterate through list and clear visited
        while(currClearVisited != null)
        {
            currClearVisited.vertex.setVisited(false);
            currClearVisited = currClearVisited.getNext();
        }

        v = verticies.find(startHubLabel);
        v.vertex.setVisited(true);
        Q.enqueue(v);
        depthLevelQueue.enqueue(0); //enqueue 0 - distance from starting node
        System.out.println("Distance from hub: " + startHubLabel ); //print start label
        while(!Q.isEmpty())
        {
            v = (LinkedList.ListNode) Q.dequeue();
            int currentDepth = (int) depthLevelQueue.dequeue(); //dequeue next node to process + corresponding depth

            adjList = getAdjacent((String)v.vertex.getLabel());
            adjList.sortList();
            adjNode = adjList.getHead();

            while (adjNode != null) //iterate through adjacent neighbours
            {
                w = verticies.find((String) adjNode.vertex.getLabel());
                if (w != null && !w.vertex.getVisited())
                {
                    w.vertex.setVisited(true);
                    Q.enqueue(w);
                    depthLevelQueue.enqueue(currentDepth + 1); //enqueue current depth but increase by 1 (exploring a new level)
                    System.out.println("Hub " + (String) w.vertex.getLabel() + ", " + currentDepth + " stops away.");
                }
                adjNode = adjNode.getNext();
            }
        }
    }

    /*shortest path algorithm using dijkstras SP algorithm - https://www.w3schools.com/dsa/dsa_algo_graphs_dijkstra.php, https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm#Pseudocode, https://stackoverflow.com/questions/28998597/how-to-save-shortest-path-in-dijkstra-algorithm */
    public int[] shortestPath(String pStartHub)
    {
        int vertexCount = getVertexCount();
        int src = verticies.nodeIndex(pStartHub);
        int[] distances = new int[vertexCount]; //store distances from starting vertex
        boolean[] visited = new boolean[vertexCount]; //track whether or not has been visited
        int[] predecessors = new int[vertexCount]; //track predesessors to print path

        for (int i = 0; i < vertexCount; i++) 
        {
            distances[i] = Integer.MAX_VALUE; //init all values to inf
            predecessors[i] = -1; // -1 means no predecessor yet
        }
        System.out.println("Distances from start hub:");

        distances[src] = 0; //starting vertex distance is 0

        for(int i = 0; i < vertexCount; i++)
        {
            int minDistance = Integer.MAX_VALUE; //asumer min distance is inf for now
            int u = -1; //u = hub with shortest distance (-1) not found yet

            for(int j = 0; j < vertexCount; j++)
            {
                if(!visited[j] && distances[j] < minDistance) //if vertex j's distance is < current min and its !visited
                {
                    minDistance = distances[j]; //becomes new min distance
                    u = j; //u becomes its index
                }
            }

            if (u == -1) 
            {
                break; //looked through all reachable verticies
            }

            visited[u] = true; //closest unvisited vertex u now visited

            //loop through verticies again
            for (int v = 0; v < vertexCount; v++) 
            {
                if (matrix[u][v] != 0 && !visited[v]) //if theres an edge with closest vertex u and its !visited
                {
                    int alt = distances[u] + matrix[u][v]; //alt (total distance to reach v through u), distance to get to u + distance from u to v
                    if (alt < distances[v]) 
                    {
                        distances[v] = alt; //if this is < than previous distance to v it becomes the new distance
                        predecessors[v] = u; //travelled to position v through u - put u's index in position of reached vertex in the array, this is the predessecors index
                    }
                }
            }
        }

        String[] labels = new String[vertexCount];
        verticies.sortList(); //make sure verticies list is sorted

        LinkedList.ListNode cursor = verticies.getHead();
        int i = 0;
        while(cursor != null) //populate an array with labels
        {
            labels[i] = cursor.vertex.getLabel();
            i++;
            cursor = cursor.getNext();
        }

        System.out.println("Hub: " + pStartHub + " - Fastest route to different hubs & times");
        
        for (int ii = 0; ii < vertexCount; ii++)
        {
            if (ii == src) { continue; } //if equals start hubs index then skip iteration

            if (distances[ii] == Integer.MAX_VALUE) //MAX VAL means there was no route to node, skip
            {
                System.out.println(labels[ii] + ": unreachable");
                continue;
            }

            Stack S = new Stack();
            int current = ii;

            while (current != -1)
            {
                S.push(labels[current]);
                current = predecessors[current];
            }

            System.out.print(labels[ii] + ": ");
            while (!S.isEmpty())
            {
                System.out.print((String) S.pop());
                if (!S.isEmpty()) { System.out.print(" - "); }
            }

            System.out.println(" (Time: " + distances[ii] + " minutes)");
        }

        return distances;
    }
}
