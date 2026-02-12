package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class revere {
	
	public static void main(String[] args) {
		
		String g ="Hemant";
		String[] t=g.split("");
		
		ArrayList n = new ArrayList(Arrays.asList(t));
		
		Collections.reverse(n);
		
		for(Object h :n) {
			System.out.print(h);
		}
	}

}
