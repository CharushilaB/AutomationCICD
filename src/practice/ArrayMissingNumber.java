package practice;

public class ArrayMissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int[] arr = {1,2,3,4,6,7,8};
		 int n = arr.length + 1; //n = total elements in array
		 int expectedSum = n * (n + 1) / 2;
		 int actualSum = 0 ;
		 for(int num : arr) {
			 actualSum += num;
		 }
		
		 int missingNum = expectedSum - actualSum;
		 System.out.println("Missing Number is: "+missingNum);
	}

}
