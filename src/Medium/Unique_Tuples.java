package Medium;

import java.util.HashSet;
import java.util.Iterator;

public class Unique_Tuples {

 public static HashSet<String> uniqueTuples( String input, int len ) {
   // your code
   HashSet<String> result = new HashSet<String>();
  	for(int i = 0; i <= input.length()-len; i++) {//0, 4-2=2
  		result.add(input.substring(i, i + len)); //0,2=aa;   1,3=aa;  2,4=ab;  
  	}
  	Iterator<String> itr = result.iterator();
  	while(itr.hasNext()) {
  		System.out.println(itr.next());
  	}
   return result;
 }

 public static void main( String[] args ) {
   String input = "aaab";
   HashSet<String> result = uniqueTuples( input, 2 );
   if( result.contains( "aa" ) && result.contains( "ab" ) ) {
     System.out.println( "Test passed." );
    
   } else {
     System.out.println( "Test failed." );
     
   }
 }
}