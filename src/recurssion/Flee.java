package recurssion;

import java.util.Scanner;

public class Flee {

	public Flee() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc1=new Scanner(System.in);
		System.out.println("Size of array::");
		int n=sc1.nextInt();
		System.out.println("No of candies eaten in a day ::");
		int k=sc1.nextInt();
		System.out.println("No of queries::");
		int p=sc1.nextInt();
		
		int arr[]=new int[n];
		int prefix[]=new int[n];
		
		System.out.println("Fill your array::");
		
		for(int i=0;i<n;i++) {
			
		arr[i]=sc1.nextInt();
			
		}
		
		for(int i=0;i<n;i++) {
			
			prefix[i]=(i==0) ? arr[i]:+prefix[i-1];
			
		}
		
		while(p-->0) {
			
			System.out.println("Enter type::");
			int t=sc1.nextInt();
			System.out.println("No of days::");
			int d=sc1.nextInt();
			int total_eaten=d*k;
			int min_value=(t==0)?0:prefix[t-1]+1;
			int max_value=prefix[t];
			boolean m=(min_value<=total_eaten && max_value>=total_eaten)?true:false;
			System.out.println(m);
			
			
			
			
			
			
		}
		
		
		
		
		

	}

}
