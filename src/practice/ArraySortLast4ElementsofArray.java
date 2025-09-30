package practice;

public class ArraySortLast4ElementsofArray {
	 public static void main(String[] args) {
	        int[] arr = {0, 34, 4, 99, 98, 19, 8, 7, 6};// {n.....n-4,n-3,n-2,n-1}
	        sortLastFour(arr);
	        System.out.println("Sorted array is:"); //we can use method -> Arrays.toString(arr)
	        printArray(arr);
	    }

	    // Method to sort the last 4 elements in ascending order
	    public static void sortLastFour(int[] arr) {
	        int n = arr.length;    // we can use int n = 4 to sort first 4 elements
	        // Sort only the last 4 elements
	        for(int i=0; i<4; i++) { //outer loop runs 4 times  
	        	for (int j=n-4; j<n-1-i; j++) {{ // Inner loop for last 4 elements  
	        		//j=n-4 skips 0-4 index & starts from index 5 i.e. 19  {n.....n-4,n-3,n-2,n-1}
	                if (arr[j] > arr[j + 1]) { // Compare and swap for ascending order  //change only for ASC 7 DSC
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }}}
	    }

	    // Method to print the array
	    public static void printArray(int[] arr) {
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	    }
	}
//to remember ->
//for(int i=0; i<4; i++) { //outer loop runs 4 times  
//for (int j=n-4; j<n-1-i; j++) //inner loop from n-4 to n-1
