package Practice;

import java.util.HashMap;
import java.util.Map;

public class mappingg {
	
	public static void main(String[] args) {
		
		Map<Character,Integer> map = new HashMap<>();
		
		map.put('s', 1);
		map.put('r', 3);
		
		System.out.println(map.get('r'));
		
	}

}
