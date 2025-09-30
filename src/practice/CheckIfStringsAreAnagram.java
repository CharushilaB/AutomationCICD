package practice;
import java.util.Arrays;
public class CheckIfStringsAreAnagram {
	    public static void main(String[] args) {
	        String str1 = "listen"; //mode , dome
	        String str2 = "silent";
	        if(areAnagram(str1, str2)){
	        System.out.println(str1+ " and "+str2 +" are anagrams");
	        }
	        else {
	             System.out.println(str1+ " and "+str2 +" are not anagrams");
	        }
	    }
	    public static boolean areAnagram(String str1, String str2){
	        str1 = str1.replaceAll("\\s", "").toLowerCase(); //replace spaces with no spaces
	        str2 = str2.replaceAll("\\s", "").toLowerCase();
	        if(str1.length() != str2.length()){
	            return false;
	        }
	        char[] charArr1 = str1.toCharArray();
	        char[] charArr2 = str2.toCharArray();
	        
	        Arrays.sort(charArr1);
	        Arrays.sort(charArr2);
	        
	        return Arrays.equals(charArr1, charArr2);
	    } 
	}



/*Both words use the same letters — just in a different order.
"listen" and "silent" are anagrams.*/
/* to remember ->
str1 = str1.replaceAll("\\s", "").toLowerCase(); //replace spaces with no spaces
str2 = str2.replaceAll("\\s", "").toLowerCase();
if(str1.length() != str2.length()){
    return false;
   return Arrays.equals(charArr1, charArr2);

}
*/