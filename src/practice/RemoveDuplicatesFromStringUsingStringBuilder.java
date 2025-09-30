package practice;
import java.util.*;
public class RemoveDuplicatesFromStringUsingStringBuilder {
	    public static void main(String[] args) {
	        String str = "CharuCharu";
	        String str2 = removeDuplicate(str);
	        System.out.println("String after removing duplicates: "+str2);
	    }
	    public static String removeDuplicate(String str){
	        str = str.toLowerCase();
	        LinkedHashSet<Character> set = new LinkedHashSet<>();
	        for(char c : str.toCharArray()){
	            set.add(c);
	        }
	        StringBuilder newStr = new StringBuilder();
	        for(char c : set){
	            newStr.append(c);
	        }
	        return newStr.toString();
	    }
}

