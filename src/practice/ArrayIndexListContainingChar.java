package practice;

import java.util.ArrayList;
import java.util.List;

class ArrayIndexListContainingChar {
public static void main(String[] args) {
        String[] words = {"girish", "priti", "charu"};
        char ch = 'i'; 
        System.out.println("List of indices having character " + ch 
		+" "+ ArraysIndex(words, ch)); //additional " " for space
    }
    public static List<Integer> ArraysIndex(String[] words, char ch){
        List<Integer> indices = new ArrayList<>();
        for(int i=0; i<words.length; i++){
            for(char c : words[i].toCharArray()){
                if(c==ch){
                    indices.add(i);
                    break;
                }
            }
        }
        return indices;
    }
}
//to remember -> declare list indices and store indices to this list & return
//indices.add(i);


/*Print without storing
class ArrayIndexListContainingChar {
    public static void main(String[] args) {
        String[] words = {"girish", "priti", "charu"};
        char ch = 'i'; 
        System.out.print("List of indices having character " + ch + ": ");
        printIndices(words, ch);
    }

    public static void printIndices(String[] words, char ch){
        for(int i = 0; i < words.length; i++){
            for(char c : words[i].toCharArray()){
                if(c == ch){
                    System.out.print(i + " ");
                    break; // Stop checking rest of the word once match is found
                }
            }
        }
        System.out.println(); // For new line at the end
    }
}
*/