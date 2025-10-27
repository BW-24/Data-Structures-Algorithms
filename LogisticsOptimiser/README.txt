Create instance of all classes via:

Graph graph = new Graph();
HashTable hashTable = new HashTable(100); **hash table inputs designed to create colisions on index 25 when of size 100
Heap heap = new Heap(100);

Graph:
graph.addVertex("A");
graph.addEdge("A", "B", 6); (6 = travel time)

System.out.println("BFS showing levels (number of stops) to each hub from A:");
graph.breadthFirstSearch("A");

System.out.println("DFS:");
graph.depthFirstSearch("A");

System.out.println("Shortest time to different hubs with paths from A:");
int[] distances = graph.shortestPath("A");
**Prints shortest path and aldo distances array can be used to fill data in Heap

Hash:
System.out.println("List of customers: ");
hashTable.printHashTable();
hashTable.insertCustomer(10337, "Lucas", "99 Murray Street", 4, "in warehouse");
hashTable.removeCustomer(12350);
heap.display(); //display heap after inserts
heap.extractPriority();//show top priority
heap.remove();//remove & display after remove
heap.insertRequest(entry.getCustomerID(), distances[rand.nextInt(distances.length)] + 1 , entry.getPriorityLevel(), "active");

Sorts:
int[] sortedSmallMerge = Sorting.mergeSort(unsortedSmallSet);
Sorting.printArray(sortedSmallMerge);
^^ same for quick sort