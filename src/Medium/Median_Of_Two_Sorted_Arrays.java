package Medium;

// find the median of the two sorted arrays.
 // ex. {1, 3} and {2} is 2


public class Median_Of_Two_Sorted_Arrays {

	private static int checkIfMedian(int n, int index) {
		if(index == (n-1)/2) {
			return 1;
		}
		if(n%2 == 0 && index == n/2) {
			return 1;
		}
		return -1;
	}

  public static double logic(int[] A, int[] B) {
		    int m = A.length;
		    int n = B.length;
		    int totalLength = m + n;

		    // Calculate the indices of the median element(s) in the merged array.
    int mid1Index = (totalLength - 1) / 2;
    int mid2Index = totalLength / 2;

    int current = 0;
    int indexA = 0;
    int indexB = 0;
    int median1 = 0;
    int median2 = 0;

    // Simulate the merge process and find the two median elements.
    while (indexA < m || indexB < n) {
        int currentElement;
        
        // Find the next smallest element from either array.
        if (indexA < m && (indexB >= n || A[indexA] <= B[indexB])) {
            currentElement = A[indexA];
            indexA++;
        } else {
            currentElement = B[indexB];
            indexB++;
        }

        // Store the median candidates.
        if (current == mid1Index) {
            median1 = currentElement;
        }
        if (current == mid2Index) {
            median2 = currentElement;
        }
        
        // If we have found both median candidates, we can stop early.
        if (current > mid2Index) {
            break;
        }
        current++;
    }

    if (totalLength % 2 == 1) {
        // Odd total length: return the middle element.
        return (double) median1;
    } else {
        // Even total length: return the average of the two middle elements.
	        return (double) (median1 + median2) / 2.0;
	    }
  }

  public static boolean pass()
  {
  boolean result = true;
  result = result && logic(new int[]{1, 3}, new int[]{2, 4}) == 2.5;
  return result;
  };

  public static void main(String[] args)
  {
	  System.out.println(logic(new int[]{1, 2, 3}, new int[]{4, 5, 6, 7}));
  if(pass())
  {
    System.out.println("pass");
  }
  else
  {
    System.out.println("some failures");
  }
  }
}