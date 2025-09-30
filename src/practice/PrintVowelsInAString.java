package practice;

import java.util.Scanner;

public class PrintVowelsInAString {
	
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String:");
        String input = scan.nextLine();
        printVowels(input);
    }
    
    public static void printVowels(String str){
        str = str.toLowerCase();
        System.out.println("Vowels in a given string are:");
        for(char ch : str.toCharArray())
        {   // if("aeiou".indexOf(ch)!=-1) only returns characters in the range 0-4 i.e. vowels
        	// to print consonants give ! condition below
        	if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') //use single quote for char '' 
            {
                System.out.print(ch + " ");
            }
        }
    }
}