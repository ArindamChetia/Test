package questionsPractices;

public class JPMorgan {
	
	
	public static int leastTimeForMaxSession(int start[],int end[]) {
		
		int maxTime=0;
		for(int i:end) {
			maxTime=Math.max(maxTime, i);
		}
		int sessionArray[]=new int[maxTime+1];
		
		for(int i=0;i<start.length;i++) {
			sessionArray[start[i]]++;
			sessionArray[end[i]]--;
		}
		
		int countSession=0;
		int minnimumTime=0;
		int countMaximumSession=0;
		for(int j=0;j<maxTime;j++) {
		  countSession+=sessionArray[j];
		  if(countSession>countMaximumSession) {
			  countMaximumSession=countSession;
			  minnimumTime=j;
		  }
			
		}
		
		
		
		return  minnimumTime;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int start[]= {2,3,7,4,7};
		int end[]= {4,5,8,7,10};
		System.out.println(leastTimeForMaxSession(start,end));
		
		

	}

}
