package Practice;

public class reverseonlywords {
	
	public static void main(String[] args) {
		
		String h = "he is doing his work";
		
		String[] t =h.split(" ");
		
		for(int i=0;i<t.length;i++) {
			
			
			rev(t[i]+" ");
			
			
			
		}
	}
	
	public static void rev(String name) {
		for(int i=name.length()-1;i>=0;i--) {
			System.out.print(name.charAt(i));
		}
	}

}
