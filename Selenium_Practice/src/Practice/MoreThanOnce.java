package Practice;

public class MoreThanOnce {
	
	public static void main(String[] args) {
		
		String k ="testingii";
		 int count=0;
		 char target='i';
		for(int i=0;i<k.length();i++) {
			if(k.charAt(i)==target) {
				count++;
			}
		}
		System.out.println("Count of "+target+":"+count);
	}}


