/*Author: Ben Wilkosz
 * Class: Merge/Quick Sort
 * Recursive merge/quick sort implementations with wrapper functions. Pseudo code from lectures used 
 */

public class Sorting 
{

    public static int[] mergeSort(int[] array)
    {
        array = mergeSortRec(array, 0, array.length - 1);
        return array;
    }

    public static int[] quickSort(int[] array)
    {
        array = quickSortRec(array, 0, array.length - 1);
        return array;
    }

    private static int[] mergeSortRec(int[] array, int leftIdx, int rightIdx)
    {   
        int midIdx;

        if(leftIdx < rightIdx)
        {
            midIdx = (leftIdx + rightIdx) / 2;
        
            mergeSortRec(array, leftIdx, midIdx); //Recurse - sort left half of current sub array
            mergeSortRec(array, midIdx + 1, rightIdx); //recurse - sort right half of current sub array
            merge(array, leftIdx, midIdx, rightIdx); //Merge L/R sub arrays
        }  
        return array; //base case - else array already sorted 
    }

    private static int[] merge(int[] array, int leftIdx, int midIdx, int rightIdx)
    {
        int[] tempArray = new int[rightIdx - leftIdx + 1];
        int ii = leftIdx; //Index for front of left sub-array
        int jj = midIdx + 1; //Index for front of right sub-array
        int kk = 0; //Index for next free element in tempArr

        while(ii <= midIdx && jj <= rightIdx) //merge sub arrays
        {
            if(array[ii] <= array[jj]) //if left sub array is less put element in temp
            {
                tempArray[kk] = array[ii];
                ii += 1;
            }
            else //if right sub array is less put element in temp
            {
                tempArray[kk] = array[jj];
                jj += 1;
            }
            kk += 1; //move to next element in temp
        }

        for(int i = ii; i <= midIdx; i++) //flush remaining elements from left subarray
        {
            tempArray[kk] = array[i];
            kk += 1;
        }
        for(int j = jj; j <= rightIdx; j++) //flush remaining elements from right subarray
        {
            tempArray[kk] = array[j];
            kk += 1;
        }
        for(int k = leftIdx; k <= rightIdx; k++) //Copy sorted temp array back to actual array
        {
            array[k] = tempArray[k - leftIdx];
        }
        return array;
    }

    private static int[] quickSortRec(int[] array, int leftIdx, int rightIdx)
    {
        int pivotIdx;
        int newPivotIdx;

        if(rightIdx > leftIdx) //array size more than 1 check
        {
            pivotIdx = (leftIdx + rightIdx) / 2; //pivot on middle element
            newPivotIdx = doPartitioning(array, leftIdx, rightIdx, pivotIdx);

            quickSortRec(array, leftIdx, newPivotIdx - 1); //sort left partition
            quickSortRec(array, newPivotIdx + 1, rightIdx); //sort right partition
        }
        return array; // base case array element <= 1 (array sorted)
    }

    private static int doPartitioning(int[] array, int leftIdx, int rightIdx, int pivotIdx)
    {
        int currIdx;
        int temp;
        int newPivotIdx;

        int pivotVal = array[pivotIdx];
        array[pivotIdx] = array[rightIdx]; //swap pivot val with most right element
        array[rightIdx] = pivotVal;

        //Find all vals smaller than pivotVal and transfer them to lefthand side of array
        currIdx = leftIdx;

        for(int ii = leftIdx; ii < rightIdx; ii++)
        {
            if(array[ii] < pivotVal)
            {
                temp = array[ii]; //If value smaller than pivot value put it on left side of array
                array[ii] = array[currIdx];
                array[currIdx] = temp;
                currIdx += 1; //Move to next value in array to compare
            }
        }
        newPivotIdx = currIdx; //Move pivot to correct position
        array[rightIdx] = array[newPivotIdx];
        array[newPivotIdx] = pivotVal;

        return newPivotIdx;
    }

    public static void printArray(int[] array)
    {
        for(int i = 0; i < array.length; i++)
        {
            System.out.print(array[i] + " ");
        }
    }
}
