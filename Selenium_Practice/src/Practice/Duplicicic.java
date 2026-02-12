package Practice;

public class Duplicicic {
	
	public static void main(String[] args) {
		
		String d[]= {"java", "char","java","need","need","meena","teena","char"};
		
		for(int i=0;i<d.length;i++) {
			for(int j=i+1;j<d.length;j++) {
				
				if(d[i]==d[j]) {
					System.out.print(d[i]+" ");
				}
			}
		}
	}

}
