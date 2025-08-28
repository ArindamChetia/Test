package greedy;

import java.util.Arrays;

public class tspPrac {
	static int graph[][]= {{12, 30, 33, 10, 45},
		       {5, 22, 9, 15, 18},
		       {29, 13, 1, 5, 12},
		       {33, 28, 16, 10, 3},
		       {1, 4, 30, 4, 1}};
	static int count,n;
	static int visited[];
	
	
	public static void tspPractice(int c) {
		int min=999;
		int visitedVertices=999;
		visited[c]=1;
		System.out.println(c+1);
		for(int i=0;i<n;i++) {
			if(graph[c][i]!=0 && visited[i]==0) {
				if(graph[c][i]<min) {
				 min=graph[c][i];
				 visitedVertices=i;
				 
				}
				
		    }
		}
		
		if(min!=999) {
			count=count+min;
			
		}
		
		if(visitedVertices==999) {
			visitedVertices=0;
			System.out.println(visitedVertices+1);
			count=count+graph[c][visitedVertices];
			return ;
			
		}
		
		tspPractice(visitedVertices);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		n=5;
		visited=new int[n];
		Arrays.fill(visited,0);
		System.out.println("The travelling nodes are:::");
		tspPractice(0);
		System.out.println("count value::"+ count);
		

	}

}
