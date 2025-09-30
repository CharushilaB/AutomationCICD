
public class StringsInJava {

	public static void main(String[] args) {
		
		//String Literal
		String s = "charushila girish deshmukh"; //string literals only creates new object if the values stored in them are different
		//Using new operator
		String s1 = new String("charushila girish deshmukh"); ////new operator creates new object for every declaration even if the values stored in them are similar

		//String[] splittedString = s1.split(" ");//splits the string from whitespace
		String[] splittedString = s1.split("girish");
		System.out.println(splittedString[0]);
		//System.out.println(splittedString[1]);
		//System.out.println(splittedString[2]);
		System.out.println(splittedString[1].trim());
		System.out.println("-------------------------------");
	
        for (int i=0; i<s1.length(); i++) //to print in forward direction
        {
        	System.out.println(s1.charAt(i));
      }
		System.out.println("-------------------------------");
		
        for (int i=s1.length()-1; i>=0; i--) //to print in reverse direction
        {
        	System.out.println(s1.charAt(i));
        	System.out.print(s1.charAt(i));
      }
	}

}
