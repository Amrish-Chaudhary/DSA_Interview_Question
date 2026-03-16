package Medium;

public class ATOI_String_To_Integer_Represent {
  
   // Takes a string str and returns the int value represented by
    // the string. 
	//For example, atoi("42") returns 42.
   
  public static int atoi(String str)
  {
  int result = 0;
  int strLength = str.length();

  for(int i = 0; i < strLength; i++)
  {
	System.out.println((int)str.charAt(i) + ", " + (int)'0' + ": " + ((int)str.charAt(i)-'0'));
    result = result*10 + str.charAt(i) - '0';
  }
  System.out.println(result);
  return result;
  };

  public static boolean pass()
  {
  boolean result = true;
  result = result && (atoi("321") == 321);
  result = result && (atoi("1") != 2);

  return result;
  };

  public static void main(String[] args)
  {
  if(pass())
  {
    System.out.println("Pass");
  }
  else
  {
    System.out.println("Some fail");
  }
  }
}