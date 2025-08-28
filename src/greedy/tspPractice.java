package greedy;

import java.util.Arrays;

public class tspPractice {
	public static int graph[][]= {{12, 30, 33, 10, 45},
		       {5, 22, 9, 15, 18},
		       {29, 13, 1, 5, 12},
		       {33, 28, 16, 10, 3},
		       {1, 4, 30, 4, 1}};
	public static int MAX=5,count=0,sum=0;
	public static int visited[]=new int[MAX];
	
	
	
	
	
	
	
	
	public static void operationTSP(int node) {
		int min=999;
		int visitedNode=999;
		visited[node]=1;
		System.out.println(" "+(1+node));
		for(int i=0;i<MAX;i++) {
			if(visited[i]==0 && graph[node][i]!=0) {
				if(min>graph[node][i]) {
					visitedNode=i;
					min=graph[node][i];
				}
			}
		}
		
		if(min!=999) {
			sum+=min;
			
		}
		if(visitedNode==999) {
			visitedNode=0;
			sum=sum+graph[node][visitedNode];
			System.out.println(" "+(1+visitedNode));
			return ;
		}
		
		operationTSP(visitedNode);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arrays.fill(visited,0);
		operationTSP(0);
		System.out.println("sum is:: "+sum);
		

	}

}
