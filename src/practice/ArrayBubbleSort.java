package practice;

public class ArrayBubbleSort {
	public static void main(String[] args) {
		int[] arr = {121, 66, 20, 5, 75, 85, 13, 34, 22}; // {n-length....n-3, n-2, n-1}
		bubbleSort(arr);
		System.out.println("Sorted Array:");
		printArray(arr);   //we can use method -> Arrays.toString(arr)
	}
	private static void bubbleSort(int[] arr) {
		// TODO Auto-generated method stub
		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {//i outer loop- to control number of passes through the array
			for (int j = 0; j < n - i - 1; j++) { // j inner loop - actual swapping & comparison of adjacent elements
				if (arr[j] > arr[j + 1])  // for descending order if (arr[j] < arr[j + 1])
				{
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
	}
	private static void printArray(int[] arr) {
        int n = arr.length;
        for(int i=0; i<n; ++i) {
        	System.out.print(arr[i] + " ");
	}
   
   }
}
//to remember -> 
//for (int i = 0; i < n - 1; i++) //outer loop
//for (int j = 0; j < n - i - 1; j++) //inner loop


