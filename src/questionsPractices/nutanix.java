package questionsPractices;

public class nutanix {
	
	public static long countMax(String arr[]) {
		int r=Integer.MAX_VALUE;
		int c=Integer.MAX_VALUE;
		for(String s:arr) {
		String s1[]=s.split(" ");
		int row=Integer.parseInt(s1[0]);
		int col=Integer.parseInt(s1[1]);
		r=Math.min(r, row);
		c=Math.min(r, col);
		}
		
		return (long)r*c;
		
	}
	
	
	public static void main(String[] args) {
		String aa[]= {"1 4","2 3","4 1"};
		StringBuilder s5=new StringBuilder();
		s5.append("Hello");
		
		//System.out.println(s5.reverse());
		 String s4="ABAAAABBABAAAABBBCC";
		 
		String s0="";
		
		for(int i=0;i<s4.length();i++) {
			if(s4.charAt(i)=='A' && s4.charAt(i+1)=='B') {
				
	         i++;
			}else if(s4.charAt(i)=='B' && s4.charAt(i+1)=='B') {
			i++;	
			}
			else {
				s0=s0+s4.charAt(i);
			}
			
		}
		System.out.println(s0);
		
	}

}
