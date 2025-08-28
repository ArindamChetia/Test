package graphs;
import java.util.*;
public class travellingKanspack {
	
	static int graph[][]= {
			   {12, 30, 33, 10, 45},
		       {56, 22, 9, 15, 18},
		       {29, 13, 8, 5, 12},
		       {33, 28, 16, 10, 3},
		       {1, 4, 30, 24, 20}};
	static int visited[]=new int[5];
	static int count;
	public static void minTravel(int c) {
		
		int min=999;
		int vis=999;
		visited[c]=1;
	 
		for(int i=0;i<5;i++) {
			if(visited[i]==0 && graph[c][i]!=0) {
				if(graph[c][i]<min) {
					min=graph[c][i];
					vis=i;
				}
			}
		}
		
		if(min!=999) {
		count=count+min;}
		
		if(vis==999) {
			vis=0;
			count=count+graph[c][0];
			return ;
			
		}
		
		minTravel(vis);
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int b[]= {7,4,7,8,1,3,4};
		Arrays.fill(visited, 0);
		//for(int i=0;i<b.length;i++) {System.out.println(b[i]);}
		minTravel(0);
		System.out.println(count);
		

	}

}
