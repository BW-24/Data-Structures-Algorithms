public class Queue
{
    //Class Fields

    protected Object[] queue;
    protected int count;

    //Constructors

    public Queue()
    {
        queue = new Object[100];
        count = 0;
    }

    public Queue(int pMaxCapacity)
    {
        queue = new Object[pMaxCapacity];
        count = 0;
    }

    //Getter
    public int getCount()
    {
        return count;
    }

    //Class Methods
    
    public boolean isEmpty()
    {
        if(count == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public boolean isFull()
    {
        if(count == queue.length)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public Object peek()
    {
        if(isEmpty() == true)
        {
            System.out.println("Cannot show top: Stack is Empty");
            return null;
        }
        else
        {
            Object topVal = queue[0];
            return topVal; 
        }
    }
}

class ShuffleQueue extends Queue
{
    //Constructor
    public ShuffleQueue()
    {
        super();
    }

    public ShuffleQueue(int pMaxCapacity)
    {
        super(pMaxCapacity);
    }

    //Class Method
    public Object peek()
    {
        if(isEmpty() == true)
        {
            System.out.println("Cannot show top: Stack is Empty");
            return null;
        }
        else
        {
            Object topVal = queue[0];
            return topVal; 
        }
    }

    //Mutators
    public void enqueue(Object pLabel)
    {
        if(isFull() == true)
        {
            throw new ArrayIndexOutOfBoundsException("Cannot enqueue: Queue is full");
        }
        else
        {
            queue[count] = pLabel;
            count += 1;
        }
    }

    public Object dequeue()
    {
        if(count == 0)
        {
            System.out.println( "Cannot dequeue: Queue is empty");
            return null;
        }
        else
        {
            Object topVal = peek();

            for(int i = 0; i < count - 1; i++)
            {
                queue[i] = queue[i + 1];
            }

            count -= 1;

            return topVal;
        }
    }
}

class CircularQueue extends Queue
{
    //class fields
    private int front;

    public CircularQueue()
    {
        super();
        front = 0;
    }

    public CircularQueue(int pMaxCapacity)
    {
        super(pMaxCapacity);
        front = 0;
    }

    //Class Method
    public Object peek()
    {
        if(isEmpty() == true)
        {
            System.out.println("Cannot show top: Queue is Empty");
            return null;
        }
        else
        {
            Object topVal = queue[front];
            return topVal; 
        }
    }

    public void enqueue(Object pLabel)
    {
        if(isFull() == true)
        {
            throw new ArrayIndexOutOfBoundsException("Cannot enqueue: Queue is full");
        }
        else
        {
            int index = (front + count) % queue.length;
            queue[index] = pLabel; 
            count += 1;
        }
    }

    public Object dequeue()
    {
        if(count == 0)
        {
            System.out.println( "Cannot dequeue: Queue is empty");
            return null;
        }
        else
        {
            Object topVal = queue[front];

            front = (front + 1) % queue.length;

            count -= 1;

            return topVal;
        }
    }
} 
    

