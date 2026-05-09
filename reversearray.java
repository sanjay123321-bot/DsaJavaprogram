package datastructure;

public class reversearray {

  public void rvereseArray(int arr[],
                  int start, int end)
  {
      int temp;
         
      while (start < end)
      {
          temp = arr[start]; 
          arr[start] = arr[end];
          arr[end] = temp;
          start++;
          end--;
      } 
  }     
     
  /* Utility that prints out an
  array on a line */
  public void printArray(int arr[], 
                          int size)
  {
      for (int i = 0; i < size; i++)
           System.out.print(arr[i] + " ");
         
       System.out.println();
  } 

  // Driver code
  public static void main(String args[]) {
	  reversearray a=new reversearray();
        
      int arr[] = {1, 2, 3, 4, 5, 6};
      a.printArray(arr, 6);
      a.rvereseArray(arr, 0, 5);
      System.out.print("Reversed array is \n");
      a.printArray(arr, 6); 
       
  }
}