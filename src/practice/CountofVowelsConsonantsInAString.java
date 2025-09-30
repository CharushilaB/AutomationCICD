package practice;
import java.util.*;
public class CountofVowelsConsonantsInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);        // Input from user
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        int vowelCount = 0;
        int consonantCount = 0;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (isAlphabet(ch)) {
                if (isVowel(ch)) {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }
        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of consonants: " + consonantCount);
        scanner.close();
    }
    // Function to check if a character is a vowel
    public static boolean isVowel(char c) {
        return "aeiou".indexOf(Character.toLowerCase(c)) != -1;
    }

    // Function to check if a character is a letter
    public static boolean isAlphabet(char c) {
        return Character.isLetter(c);
    }}

/*
class Main {
    public static void main(String[] args) {
        String str = "Charushila";
        int[] count = getVowelConsonantCount(str);
        System.out.println("Count of vowels:"+count[0]);
        System.out.println("Count of vowels:"+count[1]);
    }
    
    public static int[] getVowelConsonantCount(String input){
        input = input.toLowerCase();
        int vowelsCount = 0;
        int consonantCount = 0;
        for(char c : input.toCharArray()){
            if(c == 'a' || c=='e' || c=='i' || c=='o' || c=='u'){
                    vowelsCount++;
                }else{
                    consonantCount++;
                }
            }
        
        return new int[] {vowelsCount, consonantCount};
    }
}*/
/*return Character.isLetter(c); */
