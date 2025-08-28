package linkedlist;
class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		next=null;
	}
}

public class linkedList {
	
	public static Node head;
	linkedList(){
		head=null;
	}
	
	public static void insertEnd(int data) {
		
		 Node n1=new Node(data);
		 Node p=head;
		if(p==null) {head=n1;}else {
			
			
			while(p.next!=null) {
				p=p.next;
			}
			p.next=n1;
			
		}
		
		
	}
	
	public static void insertBegin(int data) {
		
		Node bNode=new Node(data);
		bNode.next=head;
		head=bNode;
		
		
	}
	
	public static Node Delete(Node n,int data) {
		Node prev;
		Node next;
		prev=n;
		next=n.next;
		if(prev.data==data) {
			n=prev.next;
			return n;
		}else {
			while(next.data!=data) {
				prev=next;
				next=next.next;
			}
			if(prev.next.data==data) {
			prev.next=next.next;
			return n;}else {
				return null;
			}
			
		}
		
		
	}
	
	public static void inverseList() {
		Node prev=null;
		Node current=head;
		Node next=null;
		while(current !=null) {
			next=current.next;
			current.next=prev;
			prev=current;
			current=next;
		}
		head=prev;
		
	}
	
	public static void printLinked() {
		Node p1=head;
		if(p1!=null) {
		    while(p1!=null) {
			System.out.println(p1.data);
			p1=p1.next;
			}
			
		
	}}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		linkedList l1=new linkedList();
		l1.insertEnd(32);
		l1.insertEnd(31);
		l1.insertEnd(37);
		l1.insertEnd(33);
		//l1.printLinked();
		//l1.inverseList();
		
	
		l1.insertBegin(22);
		head=l1.Delete(head,22);
		
		//l1.inverseList();
		l1.printLinked();
		
		
		

	}

}
