package practice;

public class CommonElementsOrDuplicatesFromTwoArrays {

	public static void main(String[] args) {
      int[] array1 = {0,2,3,4,5,6};
      int[] array2 = {0,3,5,6,8};
      for(int i=0; i<array1.length; i++) {
    	  for(int j=0; j<array2.length; j++) {
    		  if(array1[i]==array2[j]) {
    			  System.out.print(array1[i]+ " ");
    			  break;
    		  }
    	  }
      }

	}

}
/* to remember ->
if(array1[i]==array2[j]) */