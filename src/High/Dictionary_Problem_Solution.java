package High;

// Given a a string of letters and a dictionary, the function longestWord should
//     find the longest word or words in the dictionary that can be made from the letters
//     Input: letters = "oet", dictionary = {"to","toe","toes"}
//     Output: {"toe"}

import java.util.*;

class Dictionary {
  public String[] entries;

  public Dictionary(String[] entries) {
    this.entries = entries;
  }

  public boolean contains(String word) {
    return Arrays.asList(entries).contains(word);
  }
}

public class Dictionary_Problem_Solution {

	public static HashMap<Character, Integer> getLetterCount(String s) {
		HashMap<Character, Integer> letterCount = new HashMap<>();
		for(Character c : s.toCharArray()) {
			if(letterCount.containsKey(c)) {
				letterCount.replace(c, letterCount.get(c) + 1);
			}
			else {
				letterCount.put(c, 1);
			}
			
		}
		return letterCount;
	}
	
	private static boolean isContains(Map<Character, Integer> dictWordCount, Map<Character, Integer> lettersCount) {
        
        for (Map.Entry<Character, Integer> entry : dictWordCount.entrySet()) {
            char c = entry.getKey();
            int count = entry.getValue();

            if (lettersCount.getOrDefault(c, 0) < count) {
                return false; // Not enough letters to form the word
            }
        }

        return true;
    }
  public static Set<String> longestWord(String letters, Dictionary dict) {
	HashMap<Character, Integer> letterCount = getLetterCount(letters);
	    
	Set<String> result = new HashSet<String>();
	int maxLen = 0;
    	for(String s : dict.entries) {
		if (isContains(getLetterCount(s), letterCount)) {
            if (s.length() > maxLen) {
                result.clear(); // Clear previous results as we found a longer word
                result.add(s);
                maxLen = s.length();
            } else if (s.length() == maxLen) {
                result.add(s); // Add to the result if the word has the same length
            }
        }
	}
    return result;
  }


  public static boolean pass() {
    Dictionary dict = new Dictionary(new String[]{"to", "toe", "ttoottee", "toes", "doe", "dog", "god", "dogs", "banana"});
    boolean r = new HashSet<String>(Arrays.asList("toe")).equals(longestWord("toe", dict));
    return r;
  }

  public static void main(String[] args) {
    if(pass()) {
      System.out.println("Pass");
    } else {
      System.err.println("Fails");
    }
  }
}