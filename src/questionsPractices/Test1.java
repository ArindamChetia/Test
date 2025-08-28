package questionsPractices;

import java.util.ArrayList;
import java.util.List;

public class Test1 {
	
	public static List<String> bitPattern(List<Integer> num){
	List<String> l1=new ArrayList<>();
	StringBuilder seenAfter=new StringBuilder();
	StringBuilder seenBefore=new StringBuilder();
	int tracker=0;
	for(int i=0;i<num.size();i++) {
		if(i==num.size()-1) {
			tracker=0;
		}else {
			for(int j=i+1;j<num.size();j++) {
				if(num.get(i)==num.get(j)) {
					tracker=1;
					break;
				}else {
					tracker=0;
				}
			}
		}
		if(tracker==0) {
			seenAfter.append('0');
		}else {
			seenAfter.append('1');
		}
		
		
	}
	tracker=0;
	for(int j=num.size()-1;j>=0;j--) {
		if(j==0) {
			tracker=0;
		}else {
			for(int k=j-1;k>=0;k--) {
				if(num.get(j)==num.get(k)) {
					tracker=1;
					break;
				}else {
					tracker=0;
				}
			}
			
			
			
		}
		if(tracker==0) {
			seenBefore.append('0');
		}else {
			seenBefore.append('1');
		}
		
		
	}
	l1.add(seenBefore.reverse().toString());
	l1.add(seenAfter.toString());
	return l1;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l1=new ArrayList<>();
		l1.add(1);
		l1.add(3);
		l1.add(2);
		l1.add(3);
		l1.add(4);
		l1.add(1);
		System.out.println(bitPattern(l1));
		

	}

}
