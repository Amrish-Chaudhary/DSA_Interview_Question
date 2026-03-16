package Medium;
import java.util.ArrayList;

/**
 *  Implement power(base,exp) correctly. Assume exp is an integer.
 *
 */

public class Calculate_Power {

  /* Given base and integer exponent, compute value of base raised to the power of exponent.
   * Can you implement a solution faster than O(exp)?
   */
  public static double power(double base, int exp) {
	//your code
	ArrayList<Integer> bitExp = new ArrayList<>();
	while(exp > 0) {
		if(exp % 2 != 0) {
			bitExp.add(1);
		}
		else {
			bitExp.add(0);
		}
		exp = exp/2;
	}
	double ans = 1;
	double basePower = base;
	for(int x : bitExp) {
		if(x == 1) {
			ans = ans * basePower;
		}
		basePower = basePower*basePower;
	}
    return ans;
  }

  /* returns true if all tests pass, false otherwise */
  public static boolean doTestsPass() {
    boolean doTestsPass = true;
	double result = power(4,3);
    return  doTestsPass;
  }
  
  
  public static double doPower(double base, int exp) {
	  if(exp == 0) return 1;
	  boolean isExpMinus = false;
	  if(exp < 0)
		  isExpMinus = true;
	  double result = 1;
	  while(exp > 0) {
		  if(exp %2 == 1)
			  result *= base;
		  base *=base;
		  exp /=2;
	  }
	  return result;
  }

  public static void main( String[] args ) {
//    if (doTestsPass())
//      System.out.println("All Tests Pass");
//    else
//      System.out.println("There are test failures");
	  
	  System.out.println(doPower(2, 13));
  }
 }