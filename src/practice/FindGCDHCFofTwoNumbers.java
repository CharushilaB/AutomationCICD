package practice;
public class FindGCDHCFofTwoNumbers {
	    public static void main(String[] args) {  //Highest Common Factor or Greatest Common Divisor
	    	//Scanner scan = new Scanner(System.in); // to accept numbers from user directly
	        int num1 = 10;
	        int num2 = 15;
	        int hcf = 1;
	        System.out.println("HCF of given two numbers is:");
	        int  min = (num1<num2) ? num1 : num2;
	        for(int i=1; i<=min; i++){
	          if(num1 % i == 0 && num2 % i == 0){
	             hcf = i;
	                }
	   }    
	       System.out.println(hcf);
	    }
	}
/*Uses the ternary operator to find the smaller number among the two.
You only need to check up to the smaller of the two numbers when finding the HCF.
A loop from 1 to min, checking if both num1 and num2 are divisible by i.
If yes, then i is a common divisor.
HCF gets updated to the largest such i (last matching one in the loop).
Finally, it prints the HCF (or GCD) of the two numbers.
*/

/* int  min = (num1<num2) ? num1 : num2;
	        for(int i=1; i<=min; i++){
	                if(num1%i==0 && num2%i==0){
	                    hcf = i;
	                } */
