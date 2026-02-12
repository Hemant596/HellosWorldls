package Practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Rece {
	public static void main(String[] args) {
		
		String n = "Hemant";
		String[] t =n.split("");
		List<String> rev = Arrays.asList(t);
	Collections.reverse(rev);
	for(String r : rev) {
		System.out.print(r);
	}
		
	}

}
