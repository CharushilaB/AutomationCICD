package practice;
public class ArrayLargestSmallestNum {
	public static void main(String[] args) {
		int[] arr = { 64, 33, 1, 17, 29, 125, 46 };
		int[] result = findLargestSmallestNum(arr);
		System.out.println("Largest number from array is: " + result[0]);  //we can use method -> Arrays.toString(arr)
		System.out.println("Smallest number from array is: " + result[1]);
	}
	private static int[] findLargestSmallestNum(int[] arr) {
		int largest = arr[0]; 
		int smallest = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > largest) {
				largest = arr[i];
			}
			if (arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		return new int[] { largest, smallest };
	}
}
//to remember
//int largest = arr[0]; 
//int smallest = arr[0];
/* Inteview question based on array - 
 * 1. second smallest and second largest number-> a[1], a[n-2]
 * 2. sum & average of array elements -> sum += num;  double average = (double) sum / arr.length;
 * 3. even and odd num count -> i%2==0 , evenCount++ else oddCount++
 * 4. reverse array without sorting  -> for(int i=n-1; i>=0; i--)*/ 
 
