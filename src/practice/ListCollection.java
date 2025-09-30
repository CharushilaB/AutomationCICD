package practice;
import java.util.*;

public class ListCollection {

	    public static void main(String[] args) {
	        List <String> words = Arrays.asList("sauce", "apple", "saas", "sample");
	        for (String word : words) {
	            if (word.contains("s") && uniqueElements(word)) {
	                System.out.println(word);
	            }
	        }
	    }
	    // Helper method to check for repeating letters
	    public static boolean uniqueElements(String word) {
	        Set <Character> charset = new HashSet<>();
	        for (char ch : word.toCharArray()) {
	            if (charset.contains(ch)) {
	                return false; // duplicate found
	            }
	            charset.add(ch);
	        }
	        return true; // all characters are unique
	    }

}
