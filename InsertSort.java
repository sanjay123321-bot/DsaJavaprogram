package sorting;

public class InsertSort {
	
int i,j, len;
    /*Function to sort array using insertion sort*/
     public void insertionSort(int arr[])
    {
        len = arr.length; //calculating the length of the array
        
         for ( i = 0; i < len-1; i++) 
        { 
            int key = arr[i]; 
            int j = i - 1; 

            /* Shift elements of a[i-1 .... 0], that are greater 
            than key, to one position right of their 
            current position */ 
            while (j >= 0 && arr[j] > key)
            {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    /* A utility function to print array of size n*/
    public void printArray(int a[])
    {
        len = a.length;
        for (i = 0; i < len;i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }
    public static void main(String args[])
    {
    	InsertSort ii=new InsertSort();
        int a[] = {11, 9, 7, 15, 6, 10, 5, 17};

        System.out.println("Array Before Insertion Sort: ");
        ii.printArray(a);

        ii.insertionSort(a);

        System.out.println("Array After Insertion Sort: ");
        ii.printArray(a);
    }

}
