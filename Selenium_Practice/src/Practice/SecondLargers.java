package Practice;

public class SecondLargers {
	
	public static void main(String[] args) {
		int[] in = {2,3,4,5,6};
		
		for (int i=0;i<in.length;i++) {
			for(int j=i+1;j<in.length;j++) {
				if(in[i]<in[j]) { // 2<3
					int temp=in[i]; //temp=2
					in[i]=in[j]; // in[i]=3;
					in[j]=temp;// in[j]=2
					
				}
			}
			
		}
		System.out.println(in[0]);
	}

}
