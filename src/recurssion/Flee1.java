package recurssion;

import java.util.Scanner;

public class Flee1 {

	public Flee1() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Size of steps::");
		Scanner sc1=new Scanner(System.in);
		int n=sc1.nextInt();
		System.out.println("Create your energy cost array::");
		int cost[]=new int[n];
		
		for(int i=0;i<n;i++) {
			cost[i]=sc1.nextInt();
		}
		
		int step_array[]=new int[n];
		
		step_array[0]=cost[0];
		step_array[1]=cost[1];
		
		for(int i=2;i<n;i++) {
			step_array[i]=cost[i]+Math.min(step_array[i-1], step_array[i-2]);	
		}
		
		System.out.println(Math.min(step_array[n-1],step_array[n-2] ));
		
				

	}

}
