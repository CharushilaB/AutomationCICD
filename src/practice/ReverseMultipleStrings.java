package practice;

public class ReverseMultipleStrings {

    public static void main(String[] args) {
    	  String str = "abcd pqrs";
          System.out.println("Reversed String is: "+ reverseStrings(str));
      }
      public static String reverseStrings(String name){
          String[] words = name.split(" ");
          String result = "";
          for(String word : words){
              String reversed = "";
              for(int i=word.length()-1; i>=0; i--){
                  reversed += word.charAt(i);
              }
              result += reversed + " ";
          }
          return result.trim();
      }
}

