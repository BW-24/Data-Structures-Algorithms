/*Author: Ben Wilkosz
 * Class: Linked List
 * Linked list class modified to be used in tandem with graph class for adjacency/vertex lists. Also contains sorting algorithms from pracs to sort lists.
 */

import java.util.*;

public class LinkedList
{
    //Start with a Single-ended Singly Linked List ensuring exception handling is implemented.

    public class ListNode
    {
        //class fields
        Graph.GraphVertex vertex;
        ListNode parent;
        ListNode next;
        ListNode prev;

        //constructor
        public ListNode(Graph.GraphVertex pVertex)
        {
            vertex = pVertex;
            parent = null;
            next = null;
            prev = null;
        }

        //getters
        public Object getvertex()
        {
            return vertex;
        }

        public ListNode getNext()
        {
            return next;
        }

        public ListNode getPrev()
        {
            return prev;
        }
        
        public ListNode getParent()
        {
            return parent;
        }

        public void setNext(ListNode pNewNext)
        {
            next = pNewNext;
        } 
        
        public void setPrev(ListNode pNewPrev)
        {
            prev = pNewPrev;
        } 
    
        public void setParent(ListNode pParent)
        {
            parent = pParent;
        }
    }
    
    //class fields
    ListNode head;
    ListNode tail;

    //constructor
    public LinkedList()
    {
        head = null;
        tail = null;
    }

    //setter
    public void insertFirst(Graph.GraphVertex pVertex)
    {
        ListNode newNode = new ListNode(pVertex);
        
        if(isEmpty())
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            newNode.setNext(head); //new node points to head
            head.setPrev(newNode); //head new prev is new node
            head = newNode; //head points to new node, old head becomes second node
        }
    }

    public void insertLast(Graph.GraphVertex pVertex)
    {
        ListNode newNode = new ListNode(pVertex);

        if(isEmpty())
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
    }

    //accessors
    public boolean isEmpty()
    {
        if(head == null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public Object peekFirst()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("Cannot view element: empty list.");
        }
        else
        {
            Object nodeLabel = head.vertex.getLabel();
            return nodeLabel;
        }
    }

    public Object peekLast()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("Cannot view element: empty list.");
        }
        else
        {
            Object nodeLabel = tail.vertex.getLabel();
            return nodeLabel;
        }
    }

    public Object removeFirst()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("Cannot remove from an empty list.");
        }
        else
        {
            Object nodeLabel = head.vertex.getLabel();
            head = head.getNext(); //rm node

            if(head == null) //set head/tail to null if list now empty
            {
                head = null;
                tail = null;
            }
            else if(head.getNext() == null) //Check now for single node list
            {
                tail = head;
            }
            return nodeLabel;
        }
    }

    public Object removeLast()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("Cannot remove from an empty list.");
        }
        else
        {      
            Object nodeLabel = tail.vertex.getLabel();
            tail = tail.getPrev(); //rm node

            if(tail == null) //set head/tail to null if list now empty
            {
                head = null;
                tail = null;
            }
            else if(tail.getPrev() == null) //Check now for single node list
            {
                head = tail;
            }
            return nodeLabel;
        } 
    }

    public Object findRemove(Object label)
    {
        ListNode currNode = head;

        while(currNode != null)
        {
            if(currNode.vertex.getLabel().equals(label))
            {
                if (currNode == head && currNode == tail) 
                {
                    // Only one element in list
                    head = null;
                    tail = null;
                } else if (currNode == head) 
                {
                    head = currNode.getNext();
                    head.setPrev(null);
                } else if (currNode == tail) 
                {
                    tail = currNode.getPrev();
                    tail.setNext(null);
                } else 
                {
                currNode.getPrev().setNext(currNode.getNext());
                currNode.getNext().setPrev(currNode.getPrev());
                }
                return currNode.vertex.getLabel();
            }
            currNode = currNode.getNext();
        }
        throw new NoSuchElementException("Could not find element to remove: " + (String) label);
    }

    public void printList()
    {
        ListNode currNode = head;

        while(currNode != null)
        {
            System.out.println("Label: " + currNode.vertex.getLabel());
            currNode = currNode.next;
        }
    }

    public boolean inList(Object label)
    {
        ListNode currNode = head;

        while(currNode != null)
        {
            if(currNode.vertex.getLabel().equals(label))
            {
                return true;
            }
            else
            {
                currNode = currNode.next;
            } 
        }
        return false;
    }

    public int nodeIndex(Object label)
    {
        ListNode currNode = head;
        int index = 0;

        while(currNode != null)
        {
            if(currNode.vertex.getLabel().equals(label))
            {
                return index;
            }
            else
            {
                currNode = currNode.next;
                index++;
            } 
        }
        throw new IllegalArgumentException("Node not in list");
    }

    public int nodeCount()
    {
        ListNode currNode = head;
        int count = 0;

        while(currNode != null)
        {
            count++;
            currNode = currNode.getNext(); 
        }
        return count;
    }

    public ListNode getHead()
    {
        return head;
    }

    //Put labels in array, sort then rebuild list
    public void sortList()
    {
        int size = nodeCount();
        
        String[] labels = new String[size];
        ListNode current = head;
        ListNode tempHead = head;
        int index = 0;

        while(current != null)
        {
            String label = (String)current.vertex.getLabel();
            labels[index] = label;
            index++;
            current = current.getNext();
        }

        insertionSort(labels);

        head = null;
        tail = null;

        for(int i = 0; i < labels.length; i++)
        {
            if(labels[i] != null)
            {
                ListNode cursor = tempHead;
                while(cursor != null)
                {
                    if (cursor.vertex.getLabel().equals(labels[i])) //retrieve original node and insert into new list - rather than making a copy
                    {
                        Graph.GraphVertex vertex = cursor.vertex;
                        insertLast(vertex);
                    }
                    cursor = cursor.getNext();
                }
            }
        }
    }

    public static void insertionSort(String[] A)
    {
      int ii;
      String temp;

      for(int nn = 1; nn <= A.length - 1; nn++) // ignore first item on pass
      {
        ii = nn;
        while(ii > 0 && A[ii - 1].charAt(0) > A[ii].charAt(0)) // while next unsorted item is bigger than previous switch them 
        {
          temp = A[ii];
          A[ii] = A[ii - 1];
          A[ii - 1] = temp;

          ii = ii - 1; //continue to swap elements to the left of position nn until sorted
        }
      }
    }

    public ListNode find(Object label)
    {
        ListNode currNode = head;

        while(currNode != null)
        {
            if(currNode.vertex.getLabel().equals(label))
            {   
                return currNode;
            }
            currNode = currNode.getNext();
        }
        throw new NoSuchElementException("Element not found" + label);
    }
}
