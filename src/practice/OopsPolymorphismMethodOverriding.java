package practice;

public class OopsPolymorphismMethodOverriding {
  public static void main(String[] args) {
	  Bank b1 = new SBI(); //upcasting 
	  Bank b2 = new HDFC();
	  System.out.println("SBI rate of interest is:"+b1.getRateOfInterest()+"%");
	  System.out.println("HDFC rate of interest is:"+b2.getRateOfInterest()+"%");
  }
}
//Same method name, same parameters, different class
class Bank{
	int getRateOfInterest() {
		return 5;
	}
}

class SBI extends Bank{
	//method overridden
	int getRateOfInterest() {
		return 7;
	} 
}

class HDFC extends Bank{
	//method overridden
	int getRateOfInterest() {
		return 8;
	} 
}
/*Upcasting means treating a child class object 
 * as if it is a parent class object.*/
