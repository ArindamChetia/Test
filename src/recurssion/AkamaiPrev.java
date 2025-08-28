package recurssion;

public class AkamaiPrev {
	
	public static void shiftL(int value) {
		int count=0;
		int num=value;
	    while(value!=0) {
	    	count++;
	    	value=value/10;
	    	
	    }
	    for(int i=0;i<count-1;i++) {
	    	int op1=(int) ((num*10)+((num)/(Math.pow(10,count-1))));
	    	int in=(int) ((num)/(Math.pow(10,count-1)));
	    	int op=(int) (in*(Math.pow(10,count)));
		    num=op1-op;
		    System.out.println(num);
	    }
	    
	    
	    
	}
	   
	    
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Shift Problem
		shiftL(123);
		//////////
		int sum=0;
		int array1[]= {9876,8654,5470,3567,7954};
		//int array1[]= {4,2,1,10,6};
		for(int i=0;i<array1.length;i++) {
			sum=sum+array1[i];
		}
		int count=0;
		int term=1;
		while(term!=0) {
		
			sum+=1;
			
			term=(sum+count)%5;
			
		}
		
		System.out.println("value: "+sum/5);
		
		//////
		
		
		String s1="";
		String s2="BeT";
		int i=0;
		String cap="ABCDEFGHIJKLMNOPQRSTVUWXYZ";
		String small="abcdefghijklmnopqrstuvwwxyz";
		for(int j=0;j<s2.length();j++) {
			if((int)(s2.charAt(j))<=90) {
				System.out.println("Test1");
				i=0;
			for(char c='A';c<='Z';c++) {
				i++;
			
				if(s2.charAt(j)==c) {
					s1=s1+cap.charAt(26-i);
				}
				
				
			}
			}else {
				
				i=0;
				for(char c='a';c<='z';c++) {
					i++;
				
					if(s2.charAt(j)==c) {
						s1=s1+small.charAt(26-i);
					}
					
					
				}
				
				
				
			}
		}
		
		System.out.println(s1);
		
		/////////////////////////////////////////////////////Anagram begin;
		String ana=" ca";
		String bna="ab ";
		boolean flag=true;
		if(ana.length()==bna.length()) {
			for(int i1=0;i1<ana.length();i1++) {
				int count1=0;
				int count2=0;
				for(int j1=0;j1<bna.length();j1++) {
					if(ana.charAt(i1)==bna.charAt(j1)) {
						count1++;
					}
					
				}
				for(int j2=0;j2<ana.length();j2++) {
					if(ana.charAt(i1)==ana.charAt(j2)) {
						count2++;
					}
					
				}
				if(count1==count2) {
					flag=true;
				}
				else {
					flag=false;
					break;
				}
				
			}
		}else {
			flag=false;
		}
		
		if(flag==true) {
			System.out.println("Is Anagram");
		}else {
			System.out.println("Is Not Anagram");
		}
		
		}
}