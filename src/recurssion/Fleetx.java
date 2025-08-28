package recurssion;

import java.util.Scanner;

public class Fleetx {

	public Fleetx() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc1=new Scanner(System.in);
		
		int n=sc1.nextInt();
		long k=sc1.nextInt();
		int q=sc1.nextInt();
		
		long[] candies=new long[n];
		long[] prefix=new long[n];
		
		for(int i=0;i<n;i++) {
			candies[i]=sc1.nextLong();
			prefix[i]=candies[i]+ (i>0 ? prefix[i-1]:0);
			
		}
		
		while(q-->0) {
			
			int type=sc1.nextInt();
			int day=sc1.nextInt();
			
			long minNeeded=(type==0) ? 1:prefix[type-1]+1;
			long maxNeeded=prefix[type];
			long m=k*day;
			if(m>=minNeeded && m<=maxNeeded) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
			
			
			
		}
		
		
		
		
		
		
		
		

	}

}
