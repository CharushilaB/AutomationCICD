package practice;

public class StringStartsAndEndsWithVowel {

	public static void main(String[] args) {
		String[] words = {"amish", "neha", "isha", "amrita", "Aaji"};
		int left = 0, right = 4;
		System.out.println("Vowel strings in the range of "+left+ " to " +right+ " "
				+ "is: "+vowelStrings(words, left, right));
		//when a function returns something, int in below function
		//we have to write it this way by giving + sign as shown above
	}	
	    public static int vowelStrings(String[] words, int left, int right) {
	        int count = 0;
	        for(int i=left; i<=right; i++){
	        if(isVowelString(words[i])){
	            count++;
	        }
	        }
	        return count;
	    }
	    //stars & ends with vowels = vowelString
	    public static boolean isVowelString(String word){
	        if (word.isEmpty())  return false;	       
	        char first = Character.toLowerCase(word.charAt(0));
	        char last =  Character.toLowerCase(word.charAt(word.length()-1));
	        return isVowel(first) && isVowel(last);
	    }
	    public static boolean isVowel(char c){
	        return "aeiou".indexOf(c) != -1;
	    }
	}

/* use
 * char firstChar = word.toLowerCase().charAt(0);
        char lastChar = word.toLowerCase().charAt(word.length()-1);
        Only we want to convert whole string to lower case and to convert only first & last char use above 
 */
/* to remember
 *  char first = Character.toLowerCase(word.charAt(0));
	        char last =  Character.toLowerCase(word.charAt(word.length()-1));
	        return isVowel(first) && isVowel(last);
	    }*/
