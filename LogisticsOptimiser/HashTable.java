/*Author: Ben Wilkosz
 * Class: Hash Table
 * Basic hash table class using linear probing. 
 */

import java.io.*;
import java.util.*;

public class HashTable
{
    public class HashEntry
    {
        //class fields
        int customerID;
        String name;
        String address;
        int priorityLevel;
        String deliveryStatus;
        int state;

        //Constuctors
        public HashEntry()
        {
            customerID = 0;
            name = null;
            address = null;
            priorityLevel = 0;
            deliveryStatus = null;
            state = 0;
        }

        public HashEntry(int pCustomerID, String pName, String pAddress, int pPriorityLevel, String pDeliveryStatus)
        {
            customerID = pCustomerID;
            name = pName;
            address = pAddress;
            priorityLevel = pPriorityLevel;
            deliveryStatus = pDeliveryStatus;
            state = 1;
        }

        //setters 
        public void setCustomerID(int pCustomerID) { customerID = pCustomerID; }
        public void setName(String pName) { name = pName; }
        public void setAddress(String pAddress) { address = pAddress; }
        public void setPriorityLevel(int pPriorityLevel) { priorityLevel = pPriorityLevel; }
        public void setDeliveryStatus(String pDeliveryStatus) { deliveryStatus = pDeliveryStatus; }
        public void setState(int pState) { state = pState; }


        //getters
		public int getCustomerID() { return customerID; }
		public String getName() { return name; }
		public String getAddress() { return address; }
		public int getPriorityLevel() { return priorityLevel; }
		public String getDeliveryStatus() { return deliveryStatus; }
		public int getState() { return state; }
    }

    //class fields
    HashEntry[] hashTable;
    int count;

    //getter
    public HashEntry[] getTable() { return hashTable; }

    //constructor
    public HashTable(int pTableSize)
    {
        count = 0;
        int actualSize;

        actualSize = findNextPrime(pTableSize);
        hashTable = new HashEntry[actualSize];

        for(int ii = 0; ii < actualSize; ii++)
        {
            hashTable[ii] = new HashEntry();
        }
    }

    //Hash function - uses unique customerID as key
    public int hash(int pCustomerID) 
    {
        int hashIndex;
        hashIndex = pCustomerID % hashTable.length;
        return hashIndex;
    }
    
    //findNextPrime function from pseudo code in lecture slides 
    public int findNextPrime(int startVal)
    {
        int primeVal;

        if(startVal % 2 == 0)
            primeVal = startVal + 1;
        else
            primeVal = startVal;

        primeVal -= 2;
        boolean isPrime = false;
        while(!isPrime)
        {
            primeVal += 2;
            int ii = 3;
            isPrime = true;
            while(ii*ii <= primeVal && isPrime)
            {
                if(primeVal % ii == 0)
                    isPrime = false;
                else
                    ii += 2;
            }
        } 

        return primeVal;
    }

    //Search function from pseudocode in lecture slides using customer ID as key
    public String searchByID(int pCustomerID) 
    {
        int hashIdx = hash(pCustomerID);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;
        while (!found && !giveUp) 
        {
            if (hashTable[hashIdx] == null || hashTable[hashIdx].state == 0) //if entry null or empty
                giveUp = true;
            else if (hashTable[hashIdx].getCustomerID() == pCustomerID) //if entry found
                found = true;
            else 
                hashIdx = (hashIdx + 1) % hashTable.length; //else linear probe along hashtable
            if (hashIdx == origIdx) //if looped whole way around table give up
                giveUp = true;     
        }
        
        if (!found) 
            throw new RuntimeException("Value not found");
        
       return "CustomerID: " + hashTable[hashIdx].getCustomerID() + "\n" +
       "Name: " + hashTable[hashIdx].getName() + "\n" +
       "Address: " + hashTable[hashIdx].getAddress() + "\n" +
       "PriorityLevel: " + hashTable[hashIdx].getPriorityLevel() + "\n" +
       "DeliveryStatus: " + hashTable[hashIdx].getDeliveryStatus() + "\n";
    }
    
    public HashEntry insertCustomer(int pCustomerID, String pName, String pAddress, int pPriorityLevel, String pDeliveryStatus)
    {
        int hashIdx = hash(pCustomerID);
        int origIdx = hashIdx;

        HashEntry newCustomer = new HashEntry(pCustomerID, pName, pAddress, pPriorityLevel, pDeliveryStatus);

        //while element not empty or null and if customer doesnt already exist in location
        while (hashTable[hashIdx] != null && hashTable[hashIdx].state != 0 && hashTable[hashIdx].getCustomerID() != pCustomerID) 
        {
            hashIdx = (hashIdx + 1) % hashTable.length; //linear probe by one along hashtable until condititons are met
            if (hashIdx == origIdx) throw new RuntimeException("Table is full"); //If all of hash table explored
        }

        hashTable[hashIdx] = newCustomer; //insert customer
        count++;
        return newCustomer;
    }

    public int removeCustomer(int pCustomerID) 
    {
        int hashIdx = hash(pCustomerID);
        int origIdx = hashIdx;
        boolean found = false;
        boolean giveUp = false;

        while (!found && !giveUp) 
        {
            if (hashTable[hashIdx] == null || hashTable[hashIdx].state == 0) 
                giveUp = true;
            else if (hashTable[hashIdx].getCustomerID() == pCustomerID) 
                found = true;
            else 
                hashIdx = (hashIdx + 1) % hashTable.length;

            if (hashIdx == origIdx) 
                giveUp = true;
        }

        if (!found) 
            throw new RuntimeException("Key not found");

        int removedValue = hashTable[hashIdx].getCustomerID();
        hashTable[hashIdx].state = 0; 
        count--;


        return removedValue;
    }

    public void printHashTable() 
    {
        System.out.println("Hash Table Contents: ");
        for (int i = 0; i < hashTable.length; i++) 
        {
            HashEntry entry = hashTable[i];
            if (entry != null && entry.getState() == 1) 
            {
                System.out.println("Index " + i + ": CustomerID: " + entry.getCustomerID() +
                               ", Name: " + entry.getName() +
                               ", State: " + entry.getState());
            } 
            else 
            {
                System.out.println("Index " + i + ": EMPTY");
            }
        }
    }
}