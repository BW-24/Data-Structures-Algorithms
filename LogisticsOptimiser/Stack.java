public class Stack 
{
    //Class Fields
    private Object[] stack;
    private int count;

    //Default Constructor

    public Stack()
    {
        stack = new Object[100];
        count = 0;
    }

    public Stack(int pMaxCapacity)
    {
        stack = new Object[pMaxCapacity];
        count = 0;
    }

    //Getter
    public int getCount()
    {
        return count;
    }

    //Class methods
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
        if(count == stack.length)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    //Mutators

    public void push(Object pLabel)
    {
        if(isFull() == true)
        {
            throw new ArrayIndexOutOfBoundsException("Cannot push item: Stack is full");
        }
        else
        {
            stack[count] = pLabel;
            count += 1;
        }

    }

    public Object pop()
    {
        Object topVal = top();
        count -= 1;
        return topVal; //return popped label
    }

    //Accessors

    public Object top()
    {
        if(isEmpty() == true)
        {
            System.out.println("Cannot show top: Stack is Empty");
            return null;
        }
        else
        {
            Object topVal = stack[count - 1]; //-1 to get the index
            return topVal;
        }
    }
} 
    

