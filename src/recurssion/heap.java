package recurssion;

public class heap {
	static int arr[]= { 3, 1, 5, 10,4 };
	public static void swap(int i,int largest) {
		int temp=arr[i];
		arr[i]=arr[largest];
		arr[largest]=temp;
		
	}
	
	public static void heapify(int arr[],int i) {
	
		int largest=i;
		int left=2*i+1;
		int right=2*i+2;
		if(left<arr.length && arr[left]>arr[largest]) {
			largest=left;
		}
		if(right<arr.length  && arr[largest]<arr[right]) {
			largest=right;
		}
		if(largest!=i) {
			swap(i,largest);
			heapify(arr,largest);
		}
		
		
	}
	public static void print() {
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=(arr.length/2)-1; i>=0;i--) {
			heapify(arr,i);
			
		}
		print();

	}

}
