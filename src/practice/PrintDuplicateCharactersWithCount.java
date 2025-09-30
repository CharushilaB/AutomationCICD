package practice;
import java.util.HashMap;
import java.util.Map;

public class PrintDuplicateCharactersWithCount {
	public static void main(String[] args) {
     String str = "programmer";
     char[] chars = str.toCharArray();
     Map<Character, Integer> map = new HashMap<>();
     for(char c : chars) {
    	 map.put(c, map.getOrDefault(c, 0)+1);
     }
     for(Map.Entry<Character, Integer>entry : map.entrySet()) {
    	 if(entry.getValue()>1) {
    		 System.out.println(entry.getKey() +":"+ entry.getValue());
    	 	}
     	}
	}
}

//without hashmap
/*
 * class Main {
    public static void main(String[] args) {
        String str = "Programmer";
        str = str.toLowerCase();
        char[] chars = str.toCharArray();
        
        boolean[] visited = new boolean[chars.length];
        for(int i=0; i<chars.length; i++){
            if(visited[i])
            continue;
            
            int count = 1;
            for(int j=i+1; j<chars.length; j++){
                if(chars[i]==chars[j]){
                    count++;
                    visited[j] = true;
                }
            }
            if(count>1){
            System.out.println(chars[i]+":"+count);
            }            
        }
    }
}*/
