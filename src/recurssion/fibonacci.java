package recurssion;

public class fibonacci {
	
	public static int fib(int value) {
		if(value==0) {return 0;}
		else if(value==1) {return 1;}
		else {return fib(value-2)+fib(value-1);}
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		for(int i=0;i<5;i++) {
			System.out.println(fib(i));
		}		

	}

}
