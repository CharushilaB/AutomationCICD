	package practice;

import java.util.HashMap;
import java.util.Map;

public class CountOfStringOccurrence {

	public static void main(String[] args) {
		getStringCount("i am in pune in pune");
	}
   public static void getStringCount(String name) {
	   Map <String, Integer> wordCount = new HashMap<>();
	   String[] words = name.split(" ");
	   for(String word : words) {
		   wordCount.put(word, wordCount.getOrDefault(word, 0)+1);   
	   }
	   for(String key : wordCount.keySet()) {
		   System.out.println(key + ":" + wordCount.get(key) );
	   }
	   }
}
/* wordCount.put(word, wordCount.getOrDefault(word, 0)+1);   */
