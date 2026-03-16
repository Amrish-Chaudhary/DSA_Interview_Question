import java.util.HashSet;
import java.util.Set;

public class Mock2_1 {

	public static void main(String[] args) {
		String s = "abcdefabcdebbabcde";//		
		String s1 = "abcdefabcdebbabcdefg";
		String s2 = "aabcbde";
		 
		//"cbde
		//abcdabcde"-"abcde"
		System.out.println(findMaxSubString(s1));
	}
	
	static String findMaxSubString(String input) {
		
		int first=0, last=0;
		int maxLength = Integer.MIN_VALUE;
		Set<Character> set = new HashSet<>();
		int left=0, right=0;
		for(right=0; right<input.length(); right++) {
			
			if(set.contains(input.charAt(right))) {
				while(left<right && set.contains(input.charAt(right)) ) {
					set.remove(input.charAt(left));
					left++;
				}
			}
			set.add(input.charAt(right));
			if(maxLength < (right-left+1)) {
				maxLength = Math.max(maxLength, right-left+1);
				first = left;
				last = right;
			}	
		}
		return input.substring(first, last+1);
	}
	
	/*
	 * completeableFe Order
	 * */
}
