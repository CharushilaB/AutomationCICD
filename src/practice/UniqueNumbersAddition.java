package practice;

import java.util.HashSet;
import java.util.Set;

public class UniqueNumbersAddition {
	  public static void main(String[] args) {
	        int[] array = {4, 2, 7, 2, 4, 8, 1, 8, 3};
	        int sum = getUniqueSum(array);	        
	        System.out.println("Sum of unique numbers: " + sum);
	    }
	  
    public static int getUniqueSum(int[] array) {
        if (array == null || array.length == 0) 	{
            return 0;
        }
        
        Set<Integer> set = new HashSet<>();
        int sum = 0;
        for (int num : array) {
            if (set.add(num)) { // Only add unique numbers to sum
                sum += num;
            }
        }    
        return sum;
    }

}
