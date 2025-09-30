package practice;

public class ReverseOneStringFromMultiples {

    public static void main(String[] args) {
        String input = "This is Pune City";
        String wordToReverse = "Pune";
        String result = reverseSpecificWord(input, wordToReverse);
        System.out.println("Modified String: " + result);
    }

    public static String reverseSpecificWord(String input, String wordToReverse) {
        String reversedWord = "";
        for (int i = wordToReverse.length()-1; i>=0; i--) {
            reversedWord += wordToReverse.charAt(i);
        }
        String result = "";
        String[] words = input.split(" ");
        for (String word : words) {
            if (word.equals(wordToReverse)) {
                result += reversedWord + " ";
            } else {
                result += word + " ";
            }
        }
        return result.trim(); // Remove the trailing space
    }
}


