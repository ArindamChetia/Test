package graphs;
import java.util.LinkedList;
import java.util.Queue;
class Vertices{
	boolean visited;
	char label;
	
}

public class BFS {
    public static int MAX=999;
	public static int graph[][]=new int[MAX][MAX];
	public static Vertices visitedArray[]=new Vertices[MAX];
	public static int visitedCount=0;
	
	public static void addVertices(char label) {
		Vertices v1=new Vertices();
		v1.label=label;
		v1.visited=false;
		visitedArray[visitedCount++]=v1;
		
	}
	
	public static void addEdge(int start, int end) {
		graph[start][end]=1;
		graph[end][start]=1;
		
	}
	
	public static int getUnvisited(int value) {
		
		for(int i=0;i<MAX;i++) {
			if(graph[value][i] !=0 && !visitedArray[i].visited) {
				return i;
			}
		}
		return -1;
		
	}
	
	public static void display(int i) {
		System.out.println(visitedArray[i].label);
		
	}
	
	
	public static void bstOperation() {
		
		Queue<Integer> queue = new LinkedList<>();
		visitedArray[0].visited=true;
		display(0);
		queue.add(0);
		while(!queue.isEmpty()) {
			
			int tempVertex = queue.poll();
            int unvisitedVertex;
            while ((unvisitedVertex = getUnvisited(tempVertex)) != -1) {
                visitedArray[unvisitedVertex].visited = true;
                display(unvisitedVertex);
                queue.add(unvisitedVertex);
            }
		}
		
		for(int i=0;i<MAX;i++) {
			visitedArray[i].visited = false;
			
		}
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MAX=5;
		
		for(int i=0;i<MAX;i++) {
			for(int j=0;j<MAX;j++) {
				graph[i][j]=0;
			}
		}
		addVertices('S');
		addVertices('A');
		addVertices('B');
		addVertices('C');
		addVertices('D');
		 addEdge(0, 1);    // S - A
	     addEdge(0, 2);    // S - B
	     addEdge(0, 3);    // S - C
	     addEdge(1, 4);    // A - D
	     addEdge(2, 4);    // B - D
	     addEdge(3, 4);    // C - D
	     System.out.println("BST Operation::");
	     bstOperation();

	}

}
