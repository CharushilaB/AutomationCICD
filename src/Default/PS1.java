package Default;

import org.testng.annotations.Test;

public class PS1 extends PS{
	
	@Test
	public void testRun() 
	{	
	 PS2 ps2 = new PS2(4);
	 int a = 1;
   	 doThis();//parent class
   	 System.out.println(ps2.increment());
   	 System.out.println(ps2.decrement());
   	 //PS3 ps3 = new PS3(3);
   	 //instead of creating new object each time we can use same object ps2
   	 // By public class PS2 extends PS3 
   	 System.out.println(ps2.multiplyThree());
   	 
   	 
	}
	
}
