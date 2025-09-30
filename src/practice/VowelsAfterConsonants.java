package practice;
import java.util.Scanner;
class VowelsAfterConsonants {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = scan.nextLine();
        printVowels(input);
    }
    public static void printVowels(String str){
        str = str.toLowerCase();
        for(int i=1; i<str.length(); i++){
            char prevChar = str.charAt(i-1); 
            char currChar = str.charAt(i);
            if(!isVowel(prevChar) && Character.isLetter(prevChar) && isVowel(currChar) ) 
            {            System.out.print(currChar + " "); 
                /* to print prevChar with currChar use - sysout(prevChar + "" + currChar) otherwise ASCII will print*/
            }
        }
    }
    public static boolean isVowel(char c){
        return "aeiou".indexOf(c) != -1;
    }
}
/*Character.isLetter() is used to check
if prev char is a letter and not  a digit, character or space */

/*for conditon where nextChar should be consonant -
for(int i=0; i<str.length()-1; i++){
char nextChar = str.charAt(i+1); */

