import java.util.HashSet;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PracticeHighLevel {

	public static void main(String[] args) {
	// 1. Dictionary-Problem
		String word = "toe";
		String[] dictionary = {"to", "toe", "toes", "ote", "tos"};
		System.out.println(findLongestWordInDictionary(word, dictionary));
		
	// 2. Trap Snow 
		int[] input = new int[]{0,1,3,0,1,2,0,4,2,0,3,0};
		System.out.println(totalSnowCapped(input));
		
	// 3. Calculate Power 
		System.out.println(doPower(2, 13));
		
	// 4. FindCycleLengthInArray
		System.out.println(findCycleLength(new int[]{1, 2, 0}, 0) == 3);
	}

	private static Map<Character, Long> wordToLetterMap(String word) {
		return word.chars().mapToObj(c -> (char)c).collect(
				Collectors.groupingBy(Function.identity(), Collectors.counting()));
	}
	
	private static boolean matchLetterMap(Map<Character, Long> dictWordMap, Map<Character, Long> inputWordMap) {
		for(Map.Entry<Character, Long> e: dictWordMap.entrySet()) {
			char c = e.getKey();
			long v = e.getValue();
			if(inputWordMap.getOrDefault(c, 0L) < v)
				return false;
		}
		return true;
	}
	
	public static String findLongestWordInDictionary(String word, String[] dictionary) {
		Map<Character, Long> inputWordLetterMap = wordToLetterMap(word);
		HashSet<String> result = new HashSet<>();
		int maxLen = 0;
		for(String w: dictionary) {
			if(matchLetterMap(wordToLetterMap(w), inputWordLetterMap)) {
				if(w.length() > maxLen) {
					result.clear();
					result.add(w);
					maxLen = w.length();
				}
				else if(w.length() == maxLen)
					result.add(w);
			}
		}
		return result.toString();
		
	}
	
	
	public static int totalSnowCapped(int[] input) {
		int totalSnow = 0;
		int[] left = new int[input.length];
		int[] right = new int[input.length];
		left[0] = input[0];
		for(int i = 1; i< input.length; i++)
			left[i] = Math.max(left[i-1], input[i]);
		right[input.length-1] = input[input.length-1];
		for(int i = input.length-2; i>=0; i--)
			right[i] = Math.max(right[i+1], input[i]);
		for(int i =0; i<input.length; i++)
			totalSnow += Math.min(left[i], right[i]) - input[i];
		return totalSnow;
	}

	  public static double doPower(double base, int exp) {
		  if(exp == 0) return 1;
		  boolean isExpMinus = false;
		  if(exp < 0)
			  isExpMinus = true;
		  double result = 1;
		  while(exp > 0) {
			  if(/*(exp&1)*/ exp%2 == 1)
				  result *=base;
			  base *= base;
			  //exp >>=1;
			  exp = exp/2;
		  }
		  return result;
	  }
	  
	  public static int findCycleLength(int[] input, int startIndex) {
		  int slow = 0, fast = 0;
		  if(startIndex != 0) {slow = startIndex; fast = startIndex;}
		  int index = 0;
		  while(index < input.length) {
			  slow = input[slow];
			  fast = input[input[fast]];
			  if(slow == fast)
				  return findLength(input, slow);
		  }
		return -1;
	  }

	private static int findLength(int[] input, int slow) {
		int loopLength = 1;
		int index = input[slow];
		while(index != slow) {
			loopLength++;
			index = input[index];
		}
		return loopLength;
	}
}
