package practice;
import java.util.HashMap;
import java.util.Map;
public class CountOfCharacterOccurrence {
	public static void main(String[] args) {
		getCharCount("challenge");
	}
   public static void getCharCount(String name) {
	   Map <Character, Integer> charMap = new HashMap<>();//for alphabetical order use TreeMap<>() instead of HashMap
	   char[] charArr = name.toCharArray();
	   for(char a : charArr) {
		   //if space, then don't run this block
		   if(!String.valueOf(a).isBlank()) {
			   if(charMap.containsKey(a)) {
				   charMap.put(a, charMap.get(a)+1);
			   }
			   else {
				   charMap.put(a, 1);
			   }
		   }
	   }
	   // Print each character and its count on same line
	   //System.out.println(name + ":" + charMap);   
	   // Print each character and its count on a new line
	   //charMap.entrySet() returns a Set of key-value pairs (entries) in the Map.
       for (Map.Entry <Character, Integer> entry : charMap.entrySet()) {
           System.out.println(entry.getKey() + "=" + entry.getValue());
       }
   }
}
/*above same code can be used for String count as below:
import java.util.Map;
import java.util.HashMap;
class Main {
    public static void main(String[] args) {
        getStringCount("charu shila desh mukh desh charu");
    }   
    public static void getStringCount(String name){
        Map<String, Integer> charMap = new HashMap<>();
        String[] charArr = name.split(" ");
        for(String c : charArr){
                if(charMap.containsKey(c)){
                    charMap.put(c, charMap.getOrDefault(c,0)+1);
                }
                else{
                    charMap.put(c, 1);
                }
        }
        for(Map.Entry <String, Integer> entry : charMap.entrySet()){
        System.out.println(entry.getKey() +":"+ entry.getValue());
        }
    }
}*/
/* charMap.put(a, charMap.get(a)+1);
 * for(Map.Entry <String, Integer> entry : charMap.entrySet())*/
