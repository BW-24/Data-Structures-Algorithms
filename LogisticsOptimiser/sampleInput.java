import java.util.Random;

public class sampleInput 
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
		//graph.addEdge("H", "E", 4);

		// Connecting edge between the two cycles
		graph.addEdge("D", "E", 8);

        //HASH

        hashTable.insertCustomer(12345, "Ben", "23 John St", 1, "active");
        hashTable.insertCustomer(12346, "Curtis", "77 Computer Ave", 2, "delivered");
        hashTable.insertCustomer(12347, "James", "15 Swanstone Street", 3, "delayed");
        hashTable.insertCustomer(12348, "Harry", "99 Jules Rd", 4, "in warehouse");
        hashTable.insertCustomer(12349, "Lewis", "301 Oak Ln", 1, "active");
        hashTable.insertCustomer(12350, "Levi", "482 Canning Blvd", 5, "delivered");
        hashTable.insertCustomer(12351, "Anton", "60 Cedar Ct", 2, "delayed");
        hashTable.insertCustomer(10025, "Liam", "1 Hay Street", 1, "active");           // 10025 % 100 = 25
        hashTable.insertCustomer(10125, "Noah", "20 William Street", 2, "delivered");  // 10125 % 100 = 25
        hashTable.insertCustomer(10225, "Mia", "88 Beaufort Street", 3, "delayed");    // 10225 % 100 = 25
        hashTable.insertCustomer(10325, "Zoe", "45 Stirling Highway", 4, "in warehouse"); // 10325 % 100 = 25
        hashTable.insertCustomer(10037, "Ava", "32 Albany Hwy", 1, "active");
        hashTable.insertCustomer(10137, "Ethan", "77 Barrack St", 2, "delivered");
        hashTable.insertCustomer(10237, "Olivia", "15 Canning Hwy", 3, "delayed");
        hashTable.insertCustomer(10337, "Lucas", "99 Murray Street", 4, "in warehouse");

        Random rand = new Random();
        
        //HEAP
        /*for(HashTable.HashEntry entry : hashTable.getTable())
        {
            if(entry != null && entry.getState() != 0)
            {
                heap.insertRequest(entry.getCustomerID(), distances[rand.nextInt(distances.length)] + 1 , entry.getPriorityLevel(), "active");
            }
        } */ //Uses distances array returned from shortes path to simulate deivery times for parcels, otherwise fill from entries in hash table.
         //Can change "active to entry.getActive()"

         //SORTS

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

    }
}
