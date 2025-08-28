package greedy;

import java.util.Arrays;

public class TSP {
	
	static int graph[][]= {{12, 30, 33, 10, 45},
		       {5, 22, 9, 15, 18},
		       {29, 13, 1, 5, 12},
		       {33, 28, 16, 10, 3},
		       {1, 4, 30, 4, 1}};
	static int count;
	static int n;
	static int visited[];
	
	
	

    public static void travellingSalesman(int c) {
    	
    	int visitedVertex=999;
    	int min=999999;
    	visited[c]=1;
    	System.out.print(c+1 + " ");
    	for(int i=0;i<n;i++) {
    		
    		if((visited[i]==0)  &&  (graph[c][i]!=0)) {
    			
    			if(graph[c][i]<min) {
    				min=graph[c][i];
    				visitedVertex=i;
    			}
    			
    			
    		}
    		
    	}
    	
    	
    	
    	
    	
    	if(min!=999999) {
    		count=count+min;
    	}
    	
    	
    	if(visitedVertex==999) {
    		visitedVertex=0;
    		System.out.print(visitedVertex+1 + " ");
    		count=count+graph[c][visitedVertex];
    		return ;
    		
    	}
    	
    	
    	
    	travellingSalesman(visitedVertex);
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		n=5;
		visited=new int[n];
		Arrays.fill(visited, 0);
		System.out.print("Shortest Path: ");
        travellingSalesman(0);
        System.out.print("\nMinimum Cost: ");
        System.out.print(count);

	}

}
