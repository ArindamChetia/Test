package graphs;

class vertex{
	char label;
	boolean visited;
	
}

public class DFS {
	
	public static int value=5;
	public static int edgesMatrix[][]=new int[value][value];
	public static vertex visitedVertexMatrix[]=new vertex[value];
	public static int visitedVertexCount=0;
	
	
	public static int stack[]=new int[5];
	public static int top=-1;
	
	public static void push(int item) {
		
		stack[++top]=item;
	}
    public static int pop() {
		return stack[top--];
	}
    public static int peek() {
		return stack[top];
	}
    public static boolean isStackEmpty() {
    	if(top==-1) {
    		return false;
    	}
    	else {
    		return true;
    	}
    }
    
    
    
    
    public static void addVertex(char label){
		vertex v=new vertex();
		v.label=label;
		v.visited=false;
		visitedVertexMatrix[visitedVertexCount++]=v;
	}
	
	public static void addEdges(int start,int end) {
		edgesMatrix[start][end]=1;
		edgesMatrix[end][start]=1;
		
	}
    
    
    
    
    
    public static int getUnvisitedVertex(int index) {
    	
    	for(int i=0;i<5;i++) {
    		
    		if(edgesMatrix[index][i]==1 && !visitedVertexMatrix[i].visited) {
    			return i;
    		}
    	}
    	
    	return -1;
    	
    }
    
    public static void displayVertex(int vertexIndex) {
        System.out.print(visitedVertexMatrix[vertexIndex].label + " ");
    }
    
    
    public static void dfsOperation() {
    	
    	
    	visitedVertexMatrix[0].visited=true;
    	displayVertex(0);
    	push(0);
    	
    	
    	while(isStackEmpty()) {
    	
    		int getunvisited=getUnvisitedVertex(peek());
    		
    		if(getunvisited==-1) {
    			pop();
    		}else {
    			
    			visitedVertexMatrix[getunvisited].visited=true;
    		    displayVertex(getunvisited);
    		    push(getunvisited);
    		}
    		
    	}
    	for(int i=0;i<value;i++) {
    		visitedVertexMatrix[i].visited=false;
    	}
    	
    	
    	
    }
    
    
    
    
    
    
    
    
    
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				edgesMatrix[i][j]=0;
			} 
		}
		
		
		addVertex('S');
		addVertex('A');
		addVertex('B');
		addVertex('C');
		addVertex('D');
		addEdges(3, 0);    // S - A
        addEdges(0, 2);    // S - B
        addEdges(0, 3);    // S - C
        addEdges(1, 4);    // A - D
        addEdges(2, 4);    // B - D
        addEdges(3, 4);    //D-E
        System.out.print("Depth First Search: ");
        dfsOperation() ;
        
		

	}

}
