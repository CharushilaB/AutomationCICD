package practice;

public class ReverseStringNewWordEachTime {
	    public static void main(String[] args) {
	        String input = "This is sample code";
	        String[] words = input.split(" ");	 
	        
	         for (int i=0; i<words.length; i++) {  //print string where one word reversed at a time
	            String wordToReverse = words[i];
	            String result = reverseSpecificString(input, wordToReverse);
	            System.out.println(result);
	        }
	    }

	    public static String reverseSpecificString(String input, String wordToReverse) {
	        // Manually reverse the word without using StringBuilder
	        String reversedStr = "";
	        for (int i = wordToReverse.length() - 1; i >= 0; i--) {
	            reversedStr += wordToReverse.charAt(i);
	        }
	        // Replace the target word with its reversed version
	        String[] words = input.split(" ");
	        String result = "";
	        for (String word : words) {
	            if (word.equals(wordToReverse)) {
	                result += reversedStr + " ";
	            } else {
	                result += word + " ";
	            }
	        }
	        return result.trim(); // Remove trailing space
	    }
	}
	
/*//Always pick the second word
  if (words.length > 1) { // Ensure there is a second word to reverse
  String wordToReverse = words[1]; 

  //Start from index 1 to skip the first word ("This") ascending
  for (int i = 1; i < words.length; i++) {
    
  //Start from index 1 to skip the first word ("This") descending
  for (int i = words.length-1; i >=0; i--) {

  //take word at position i
  String wordToReverse = words[i]; 
  
  */
