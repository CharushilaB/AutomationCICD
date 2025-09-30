package practice;

public class CommonElementsOrDuplicatesFromOneArray {

	public static void main(String[] args) {
      int[] arr = {1,1,2,3,2,3,0,0,4,5,6,7,6,7};
      System.out.println("Duplicate elements in the array are:");
      for(int i=0; i<arr.length; i++) {
    	  for(int j=i+1; j<arr.length; j++){
    		  if(arr[i]==arr[j]) {
    			  System.out.println(arr[i]); //inner loop keeps executing until it does not find duplicate
    			  break;
    		  }
    	  }}
      }
}
/* Using HashSet
import java.util.*;
class Main {
    public static void main(String[] args) {
        System.out.println("Duplicates from the array are:");
        int[] arr = {0,0,1,2,3,4,4,5,6,7,7};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for(int num : arr){
            if(!seen.add(num)){
            duplicates.add(num);
             //add to seen if not present or else add to duplicates 
            //(add returns false if element is already present in seen)
            }
        }
        for(int num : duplicates){
            System.out.println(num);
        }
    }
}
 */
/* for(int j=i+1; j<arr.length; j++) */
