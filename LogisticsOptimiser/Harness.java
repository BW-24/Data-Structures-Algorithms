import java.util.*;

public class Harness 
{
    public static void main(String[] args)
    {
        Graph graph = new Graph();
        HashTable hashTable = new HashTable(100);
        Heap heap = new Heap(100);

        //GRAPH
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        graph.addVertex("F");
        graph.addVertex("G");
        graph.addVertex("H"); // disconnected

        // Cycle 1: A-B-C-D-A
		graph.addEdge("A", "B", 6);
		graph.addEdge("B", "C", 4);
		graph.addEdge("C", "D", 5);
		graph.addEdge("D", "A", 3);

		// Cycle 2: E-F-G-H-E
		graph.addEdge("E", "F", 7);
		graph.addEdge("F", "G", 2);
		graph.addEdge("G", "E", 6);

		// Connecting edge between the two cycles
		graph.addEdge("D", "E", 8);


        System.out.println("Graph as adjacency list:");
        graph.displayAsList();
        System.out.println();

        System.out.println("BFS showing levels (number of stops) to each hub from A:");
        graph.breadthFirstSearch("A");
        System.out.println();

        System.out.println("DFS:");
        graph.depthFirstSearch("A");
        System.out.println();

        System.out.println("Shortest time to different hubs with paths from A:");
        int[] distances = graph.shortestPath("A");
        System.out.println();

        //HASHTABLE

        hashTable.insertCustomer(12345, "Ben", "23 John St", 1, "active");
        hashTable.insertCustomer(12346, "Curtis", "77 Computer Ave", 2, "delivered");
        hashTable.insertCustomer(12347, "James", "15 Swanstone Street", 3, "delayed");
        hashTable.insertCustomer(12348, "Harry", "99 Jules Rd", 4, "in warehouse");
        hashTable.insertCustomer(12349, "Lewis", "301 Oak Ln", 1, "active");
        hashTable.insertCustomer(12350, "Levi", "482 Canning Blvd", 5, "delivered");
        hashTable.insertCustomer(12351, "Anton", "60 Cedar Ct", 2, "delayed");
        hashTable.insertCustomer(10025, "Liam", "1 Hay Street", 1, "active");           // 10025 % 101 = 26 (all index's taken)
        hashTable.insertCustomer(10125, "Noah", "20 William Street", 2, "delivered");  // 10125 % 101 = 25
        hashTable.insertCustomer(10225, "Mia", "88 Beaufort Street", 3, "delayed");    // 10225 % 101 = 24
        hashTable.insertCustomer(10325, "Zoe", "45 Stirling Highway", 4, "in warehouse"); // 10325 % 101 = 23
        hashTable.insertCustomer(10037, "Ava", "32 Albany Hwy", 1, "active");
        hashTable.insertCustomer(10137, "Ethan", "77 Barrack St", 2, "delivered");
        hashTable.insertCustomer(10237, "Olivia", "15 Canning Hwy", 3, "delayed");
        hashTable.insertCustomer(10337, "Lucas", "99 Murray Street", 4, "in warehouse");

        System.out.println("List of customers: (Pre Remove)");
        hashTable.printHashTable(); //print after inserts
        System.out.println();
        hashTable.removeCustomer(12350); //index 28
        hashTable.removeCustomer(12351); //index 29

        System.out.println("List of customers: (Post Remove)");
        hashTable.printHashTable(); //print after removes
        System.out.println();

        //HEAP

        Random rand = new Random();
        
        /*Fill heap with requests from info in hashTable - random distances chosen from distances array returned by shortestPath to represent
         delivery times for requests, all deliveries put as active*/

        /*for(HashTable.HashEntry entry : hashTable.getTable())
        {
            if(entry != null && entry.getState() != 0)
            {
                heap.insertRequest(entry.getCustomerID(), distances[rand.nextInt(distances.length)] + 1 , entry.getPriorityLevel(), "active");
            }
        }*/

        heap.insertRequest(12345, 2, 3, "active");
        heap.insertRequest(10034, 10, 8, "active");
        heap.insertRequest(13325, 5, 1, "active");
        heap.insertRequest(10678, 7, 6, "active");
        heap.insertRequest(12123, 3, 2, "active");

        System.out.println("Heap: \n");
        heap.display(); //display heap after inserts
        System.out.println("Top Priority: " + heap.extractPriority());
        heap.extractPriority();//show top priority
        heap.remove();//remove & display after remove
        System.out.println("\nHeap after removing top priority: ");//show top priority \n");
        heap.display();
        heap.extractPriority();

        //MERGE/QUICK SORT

        int[] unsortedSmallSet = new int[100];
        int[] unsortedMedSet = new int[500];
        int[] unsortedLargeSet = new int[1000];       //create arrays 100, 500, 1000

        for (int i = 0; i < unsortedSmallSet.length; i++) 
        {
            unsortedSmallSet[i] = rand.nextInt(100);  //fill arrays with random numbers from 1-100 (mins)
        }
        for (int i = 0; i < unsortedMedSet.length; i++) 
        {
            unsortedMedSet[i] = rand.nextInt(100);  
        }
        for (int i = 0; i < unsortedLargeSet.length; i++) 
        {
            unsortedLargeSet[i] = rand.nextInt(100);  
        }

        System.out.print("Pre merge sort: ");
        System.out.print("\n\n");
        System.out.println("Small: ");
        Sorting.printArray(unsortedSmallSet);
        System.out.print("\n\n");
        System.out.println("Med: ");
        Sorting.printArray(unsortedMedSet);
        System.out.print("\n\n");
        System.out.println("Large: ");
        Sorting.printArray(unsortedLargeSet);
        System.out.print("\n\n");

        int[] sortedSmallMerge = Sorting.mergeSort(unsortedSmallSet);
        int[] sortedMedMerge = Sorting.mergeSort(unsortedMedSet);
        int[] sortedLargeMerge = Sorting.mergeSort(unsortedLargeSet);

        System.out.println("Post merge sort: ");
        System.out.print("\n\n");
        System.out.println("Small: ");
        Sorting.printArray(sortedSmallMerge);
        System.out.print("\n\n");
        System.out.println("Med: ");
        Sorting.printArray(sortedMedMerge);
        System.out.print("\n\n");
        System.out.println("Large ");
        Sorting.printArray(sortedLargeMerge);
        System.out.print("\n\n");
        System.out.print("\n");
        System.out.print("\n\n");

        for (int i = 0; i < unsortedSmallSet.length; i++) 
        {
            unsortedSmallSet[i] = rand.nextInt(100);  //randomise again for quick sort
        }
        for (int i = 0; i < unsortedMedSet.length; i++) 
        {
            unsortedMedSet[i] = rand.nextInt(100);  
        }
        for (int i = 0; i < unsortedLargeSet.length; i++) 
        {
            unsortedLargeSet[i] = rand.nextInt(100);  
        }

        System.out.println("Pre Quick sort: ");
        System.out.print("\n\n");
        System.out.println("Small: ");
        Sorting.printArray(unsortedSmallSet);
        System.out.print("\n\n");
        System.out.println("Med: ");
        Sorting.printArray(unsortedMedSet);
        System.out.print("\n\n");
        System.out.println("Large: ");
        Sorting.printArray(unsortedLargeSet);
        System.out.print("\n\n");

        int[] sortedSmallQuick = Sorting.quickSort(unsortedSmallSet);
        int[] sortedMedQuick = Sorting.quickSort(unsortedMedSet);
        int[] sortedLargeQuick = Sorting.quickSort(unsortedLargeSet);

        System.out.print("Post quick sort: ");
        System.out.print("\n\n");
        System.out.println("Small: ");
        Sorting.printArray(sortedSmallQuick);
        System.out.print("\n\n");
        System.out.println("Med: ");
        Sorting.printArray(sortedMedQuick);
        System.out.print("\n\n");
        System.out.println("Large: ");
        Sorting.printArray(sortedLargeQuick);
        System.out.print("\n\n"); 
    }
        
}
