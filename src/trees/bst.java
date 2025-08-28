package trees;

class Node{	
	int data;
	Node left;
	Node right;
	Node(int data){
		this.data=data;
		left=null;
		right=null;
	}
	
}

public class bst {
	
	public static Node root;
//	static int w=9;
	public bst() {
		root=null;
	}
	public static Node insert(int data,Node n) {
		if(n==null) {
			n=new Node(data);
			
		}else if(data<n.data) {
			n.left=insert(data,n.left);
			
		}
		else {
			n.right=insert(data,n.right);
			
		}
		
		return n;
		
		
	}
	
	public static Node delete(Node n, int data) {
		Node l,r,buf;
		//pointer Node
		l=n.left;
		r=n.right;
		if(data==n.data) {
			if(n.right==null) {
				n=n.left;
				return n;
				
			}else if(n.left==null) {
				n=n.right;
				return n;
			}else {
				Node pp,p1;
				pp=r;
				p1=r;
				while(p1.left!=null) {
					p1=p1.left;
				}
				p1.left=l;
				return pp;
				
			}
			
		}
		if(data<n.data) {
			
			n.left=delete(n.left,data);;
			
			
		}else {
			
			n.right=delete(n.right,data);
			
		}
		
		
		return n;
		
	}
	
	
	
	
	
	
	
	public static void printTree(Node node, String prefix) {
	      if(node == null)
	         return;
	     
	      printTree(node.left ,  prefix+"        " );
	      System.out.println(prefix + "-----------" + node.data);
	      printTree(node.right , "       "+prefix);
	    
	   }
	
	 public static int maxValue(Node n) {
		 if (n == null) {
	            return Integer.MIN_VALUE;
	        }
		
		 int data=n.data;
		 int left=maxValue(n.left);
		 int right=maxValue(n.right);
		 return Math.max(data, Math.max(left, right));
	 }
	 public static int minValue(Node n) {
		 if (n == null) {
	            return Integer.MAX_VALUE;
	        }
		
			 int data=n.data;
			 int left=minValue(n.left);
			 int right=minValue(n.right);
			 return Math.min(data, Math.min(left, right));
		
	 }
	 
	 
	public static boolean verifybst(Node n) {
		
		if(n==null) {
			return true;
			
		}
		
		if(n.left!=null && n.data<maxValue(n.left)) {
			return false;
			
		}
		if(n.right!=null && n.data>minValue(n.right)) {
			return false;
		}
		if(verifybst(n.left)==false || verifybst(n.right)==false ) {
			return false;
		}
		
		return true;
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bst b1=new bst();
		root=b1.insert(55, root);
		root=b1.insert(20, root);
		root=b1.insert(10000, root);
		root=b1.insert(80, root);
		root=b1.insert(50, root);
		root=b1.insert(35, root);
		root=b1.insert(15, root);
		root=b1.insert(65, root);
		printTree(root, "    ");
		System.out.println("++++++++++++++++++++++++");
		
		root=b1.delete(root, 55);
		
		printTree(root, "    ");
		System.out.println("++++++++++++++++++++++++");
		
		System.out.println("Max Value"+minValue(root));
		System.out.println("Verify Node"+verifybst(root));
		
//		int l=48;
//		w=99;
//		System.out.println("wwwwww"+w);
		
		

	}

}
