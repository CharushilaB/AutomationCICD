import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConditionalStatements {

	public static void main(String[] args) {
		
	int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12};
	
	for (int i=0; i<arr.length; i++) {
		if(arr[i]%2 == 0) {
			System.out.println(arr[i]);
			System.out.println("***********************");	
			break;
			}		
		else {
			System.out.println(arr[i] +" is not a multiple of 2");
			System.out.println("***********************");			
		}
	}	
	//ArrayList	
	//ArrayList a = new ArrayList();
	ArrayList<String> a = new ArrayList<String>();
	a.add("charu");
	a.add("priti");
	//a.get(0);//to get value of a[0]
	System.out.println(a.get(1));
	System.out.println("***********************");	

	String[] name = {"charu", "priti", "girish"};
	List <String> nameArrayList = Arrays.asList(name);
	//nameArrayList.contains("priti"); //used arrayList contains() method
	System.out.println(nameArrayList.contains("priti"));//gives boolean output
	
	
	}
}
