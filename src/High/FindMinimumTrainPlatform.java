package High;

public class FindMinimumTrainPlatform {

	public static void main(String[] args) {
		int arr[] = { 900, 940, 950, 1100, 1500, 1800 };
		int dep[] = { 910, 1200, 1120, 1130, 1900, 2000 };
		
		int arr1[] = { 900, 940, 930, 1100, 1500, 1800 };
		int dep1[] = { 910, 1200, 1120, 1130, 1900, 2000 };
		System.out.println(findPlatform(arr, dep, arr.length));
		System.out.println(findPlatform(arr1, dep1, arr1.length));

	}

	private static int findPlatform(int arr[], int dep[], int n) {
		int maxPlatform=1;
		int platfrom = 1;
		if(arr.length==1 && dep.length==1)
			return platfrom;
		else
			for(int i=1; i<n; i++) {
				if(arr[i] > arr[i-1] && dep[i] < dep[i-1]) //arrival is later, but departure is early
					platfrom++;
				else if(arr[i] < arr[i-1] && dep[i] < dep[i-1] && dep[i] > arr[i-1]) // arrival is first, but deprature is first
					platfrom++;
				else if(arr[i] > arr[i-1] && arr[i] < dep[i-1]) // arrival is before then previous departure
					platfrom++;
				else if(arr[i] > arr[i-1] && dep[i] > dep[i-1]) //arrival is later, but departure is early 
					if(platfrom > 1) platfrom--;
					
				maxPlatform = Math.max(maxPlatform, platfrom);
			}
		return maxPlatform;
	}
}
