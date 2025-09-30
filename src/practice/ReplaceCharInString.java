package practice;

public class ReplaceCharInString {

	public static void main(String[] args) {
		// Without replace() method
       String str = "i love java program";
       System.out.println("Original String: "+str);
       char[] chars = str.toCharArray();
       for(int i=0; i<chars.length; i++) {
    	   if(chars[i] == ' ') {
    		   chars[i] = '-';
    	   }
       }
       str = new String(chars);
       System.out.println("Modified String: "+str);//convert char array into string
	}

}
//with replace() & replaceAll() method
//str = str.replace(' ' , '-'); or  str = str.replaceAll(" ", "-"); 