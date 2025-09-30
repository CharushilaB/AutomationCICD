package Default;

	import java.util.LinkedHashSet;
	import java.util.Arrays;

	class RemoveDuplicatesUsingLinkedHashSet {
		
	    public static void main(String[] args) {
	        int[] arr = {0,1,1,2,3,8,5,6,6,2,1,0};
	        int[] uniqueArr = removeDuplicates(arr);
	        System.out.println("Array after removing duplicates: "+Arrays.toString(uniqueArr));
	    }
	    public static int[] removeDuplicates(int[] arr){
	   LinkedHashSet<Integer> set = new LinkedHashSet<>();
	   for(int num : arr){
	      set.add(num);
	  }
	  int j=0;
	  int[] uniqueArr = new int[set.size()];
	  for(int num : set){
	      uniqueArr[j++] = num;
	  }
	  return uniqueArr;
	    }
	}
	/* Arrays.toString() method in Java to convert an array into a human-readable string representation. This is especially useful for printing arrays because Java does not directly support printing an array using System.out.println().*/
