/*Author: Ben Wilkosz
 * Class: Heap
 * Heap class with custom priority calculation. Designed to take input from parameters given by graph (delivery times) and hash table class 
 */

public class Heap 
{
    public class HeapEntry
    {
        //class fields
        int priority;
        int customerID;
        String deliveryStatus;

        //getter
        public int getPriority()
        {
            return priority;
        }
        public int getCustomerID()
        {
            return customerID;
        }
        public String getDeliveryStatus()
        {
            return deliveryStatus;
        }

        //Constructor
        public HeapEntry(int pCustomerID, int pDeliveryTime, int pPriority, String pDeliveryStatus)
        {
            priority = (6 - pPriority) + 1000 / pDeliveryTime;
            customerID = pCustomerID;
            deliveryStatus = pDeliveryStatus;
        }
    }

    //class fields
    HeapEntry[] heap;
    int count;

    public Heap(int pHeapSize)
    {
        heap = new HeapEntry[pHeapSize];
        count = 0;
    }

    public void insertRequest(int pCustomerID, int pDeliveryTime, int pPriority, String pDeliveryStatus)
    {
        if (!pDeliveryStatus.equals("active")) //only accept active deliveries
        {
            return;
        }
        if (count >= heap.length) 
        {
            throw new ArrayIndexOutOfBoundsException("Heap is full");
        }

        HeapEntry newRequest = new HeapEntry(pCustomerID, pDeliveryTime, pPriority, pDeliveryStatus);
        heap[count] = newRequest;
        trickleUp(count);
        count ++;
    }

    public void remove()
    {
        HeapEntry temp;

        if (count <= 0) 
        {
            throw new ArrayIndexOutOfBoundsException("Heap is empty");
        }

        temp = heap[0];
        heap[0] = heap[count - 1];
        count--;
        trickleDown(0);
    }

    public String extractPriority()
    {
        return "Highest Priority: " + String.valueOf(heap[0].getPriority()) + ", (ID:" + String.valueOf(heap[0].getCustomerID()) + "Status:" + heap[0].getDeliveryStatus();
    }

    public void display()
    {
        System.out.println("Out for delivery: ");
        for(int i = 0; i < count; i++)
        {
            System.out.print("Priority: " + heap[i].getPriority() + ", ID: " + heap[i].getCustomerID() + " Status: " + heap[i].getDeliveryStatus() + "\n\n");
        }
    }

    private HeapEntry[] trickleUp(int curIdx)
    {
        int parentIdx;
        HeapEntry temp;

        parentIdx = (curIdx - 1) / 2;

        if(curIdx > 0)
        {
            if(heap[curIdx].getPriority() > heap[parentIdx].getPriority())
            {
                temp = heap[parentIdx];
                heap[parentIdx] = heap[curIdx];
                heap[curIdx] = temp;
                trickleUp(parentIdx);
            }
        }
        return heap; // base case: heap[curIdx].getPriority() > heap[parentIdx].getPriority()
    }

    private HeapEntry[] trickleDown(int curIdx)
    {
        int lChildIdx; 
        int rChildIdx;
        int largeIdx;
        HeapEntry temp;

        lChildIdx = curIdx * 2 + 1;
        rChildIdx = lChildIdx + 1;

        if(lChildIdx < count)
        {
            largeIdx = lChildIdx;
            if(rChildIdx < count)
            {
                if(heap[lChildIdx].getPriority() < heap[rChildIdx].getPriority())
                {
                    largeIdx = rChildIdx;
                }
            }
            if(heap[largeIdx].getPriority() > heap[curIdx].getPriority())
            {
                temp = heap[largeIdx];
                heap[largeIdx] = heap[curIdx];
                heap[curIdx] = temp;
                trickleDown(largeIdx);
            }
        }
        return heap;
    }
}
