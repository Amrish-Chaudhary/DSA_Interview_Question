
/*
 * There have a string that contains numbers in repeated manner. Write a Java program to read the string, and find the count of each number.

Output would be total count of number then reapected number.


I mean Three 1's, Two 2's.


Input : 11122533

output : 3 1 2 2 1 5 2 3

0







Product of all elements in the input array except input[i]  
 int input[] = {1,2,3,4,5};
        left = [1, 1, 2, 6, 24]
        right = [120,60,20,5,1]
        // this is the output
        // And it should works for zeroes and negative also
        // for this input {1,2,3,4,5} also you need to check
        // int[] output = {120,60,40,30,24};
         * 
         * {1,2,3,0,5} = 
         * {1,-2,3,-4,5} = 
         * 
         * 
 * */
public class Mock {

	public static void main(String[] args) {
		printNumberCount("11122533");
		int input[] = {1,2,3,4,5};
		productOfNumber(input);
	}
	
	static void printNumberCount(String input) {
		if(input != " ") {
			int count = 1;
			StringBuilder result = new StringBuilder();
			char num = input.charAt(0);
			for(int i = 1; i< input.length(); i++) {
				if(num == input.charAt(i)) {
					count++;
				}
				else {
					result = result.append(count).append(num);
					num = input.charAt(i);
					count = 1;
				}
			}
			result = result.append(count).append(num);
			System.out.println(result);
		}
		else
		System.out.println("0");
	}
	
	static void productOfNumber(int[] input) {
		int n = input.length;
		int[] left = new int[n];
		int[] right = new int[n];
		//int result[]= new int[n];
		
		left[0] = 1;
		right[n-1] = 1;
		
		for(int i = 1; i<n; i++) {
			left[i] = left[i-1]*input[i-1];
		}
		for(int i = n-2; i>=0; i--) {
			right[i] = right[i+1]*input[i+1];
		}
		for(int i = 0; i<n; i++) {
			left[i]= left[i]*right[i];
		}
		
		//for print
		for(int i: left)
			System.out.println(i);
		
	}
}
