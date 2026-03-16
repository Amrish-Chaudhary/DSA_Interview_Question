import java.util.PriorityQueue;

public class Mock2 {

	
	public static void main(String[] args) {
		
		int[] input = {42, 40, 41, 38, 39};
		int k = 2;
		System.out.println(findMin(input, k));
		System.out.println(findKthLargestViaMaxHeap(input, k));
		System.out.println(findKthSmallestViaMinHeap(input, k));
		
	}
	
	static int findMin(int[] arr, int n){
		if(arr == null || arr.length ==0)
			return 0;
		sort(arr);
		return arr[n-1];
	}
	
	static int findKthSmallestViaMinHeap(int arr[], int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		for(int i=0; i<arr.length; i++) {
			pq.add(arr[i]);
		}
		int f = k-1;
		while(f>0) {
			pq.remove();
			f--;
		}
		return pq.peek();
	}
	
	static int findKthLargestViaMaxHeap(int arr[], int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>((a,b) -> b-a);
		for(int i=0; i<arr.length; i++) {
			pq.add(arr[i]);
		}
		int f = k-1;
		while(f>0) {
			pq.remove();
			f--;
		}
		return pq.peek();
	}
	
	static void sort(int arr[]) {
		for(int i =0; i< arr.length; i++) {
			for(int j = 0; j<=arr.length-2; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}
	
}
