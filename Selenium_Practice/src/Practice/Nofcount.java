package Practice;

import java.util.HashMap;
import java.util.Map;

public class Nofcount {
 public static void main(String[] args) {
	 String input = "teet";
	 
     Map<Character, Integer> map = new HashMap<Character,Integer>();
     
     char[] str= input.toCharArray();
     
     for(char c :str) {
    	 if(map.containsKey(c)) {
    		 map.put(c, map.get(c)+1);
    	 }else {
    		 map.put(c, 1);
    	 }
     }
     for(Map.Entry<Character, Integer> entry : map.entrySet()) {
    	 System.out.println(entry.getKey()+":"+entry.getValue());
     }
     
     
     
     
    		 }
}
