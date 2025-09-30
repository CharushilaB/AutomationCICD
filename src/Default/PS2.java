package Default;

import org.testng.annotations.Test;

public class PS2 extends PS3{

	int a; //class variable
	public PS2(int a) { 
		super(a);
		// here a is an instance variable, scope is limited to this constructor block
		this.a = a;     
		// TODO Auto-generated constructor stub
	}
	
	public int increment() {
     a = a + 1;
     return a;
	}
	
	public int decrement() {
	     a = a-1;
	     return a;
		}
}
