package recurssion;

import java.util.*;

public class Pracrice {

	public Pracrice() {
		// TODO Auto-generated constructor stub
	}
	
	public static int myValue(int arr[], int arr1[]) {
		
		ArrayList<int[]> events=new ArrayList<>();
		for(int i=0;i<arr.length;i++) {	
			events.add(new int[] {arr[i],1});
			events.add(new int[] {arr1[i],-1});
		}
		
		events.sort((a,b)->a[0]==b[0]?Integer.compare(a[1], b[1]):Integer.compare(a[0], b[0]));
		int maxvalue=0;
		int a=0;
		int b=0;
		for(int[] event:events) {
			a=+event[1];
			if(a>=maxvalue) {
			maxvalue=a;	
			b=event[0];
			}
		}
		
		return maxvalue;
	} 

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
