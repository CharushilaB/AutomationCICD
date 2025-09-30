package practice;
import java.util.ArrayList;

public class PrintSubstringsWithCount {
    public static void main(String[] args) {
        String str = "sasavhashhshbjbnbnsbnbnbsnbns";
        char ch = 's';
        ArrayList<String> substrings = getSubstrings(str, ch);
        System.out.println("Substrings found:");
        for (int i=0; i<substrings.size(); i++) {
        System.out.println((i + 1) + ". " + substrings.get(i));
        }
    }
    public static ArrayList<String> getSubstrings(String str, char ch) {
        ArrayList <String> result = new ArrayList<>();
         for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) == ch) {
                for (int j=i + 1; j<str.length(); j++) {
                    if (str.charAt(j) == ch) {
                    	result.add(str.substring(i, j + 1)); 
  /*This extracts a part of the string starting at index i and ending at index j, including j.
  Why j + 1? Because in Java, substring(start, end) includes start index, but excludes end index.*/
                    }
                }
            }
        }
        return result;
    }
}

/*Basically:
Outer loop finds first s → i
Inner loop finds next s → j
Extract substring from i to j and add it to result 
to remember-
        ArrayList<String> substrings = getSubstrings(str, ch);
        for (int i = 0; i < substrings.size(); i++) {
        System.out.println((i + 1) + ". " + substrings.get(i));
*/


