import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Test5 {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        int maxIndex = nums.length-1;
        int temp = 0;
        int i=0;
        
        while(i<maxIndex) {
        	if(nums[i]== val) {
        		while(maxIndex>=0 && nums[maxIndex]== val) {
    				maxIndex--;
    				count++;
    			}
        		if(nums[maxIndex] != val) {
        			temp = nums[i];
        			nums[i]= nums[maxIndex];
        			nums[maxIndex] = temp;
        			count++;
        			i++;
        			maxIndex--;
        		}
        	}
        	i++;
        }
        
        
        
        for(int j :  nums)
        System.out.print(j + ", ");
        System.out.println("count="+count);
        return nums.length-count;
    }
    public static void main(String[] args) {
    	//[0,1,2,2,3,0,4,2]
//    	int[] nums = new int[] {3,3,3,3};
//    	int[] nums = new int[] {0,1,2,2,3,0,4,2};
//    	int len = new Test5().removeElement(nums, 2);
//    	 int[] subArray = Arrays.copyOfRange(nums, 0, len);
//
//         System.out.println("Subarray: " + Arrays.toString(subArray));
         
         //System.out.println(removeDuplicates(new int[] {0,0,1,1,1,1,2,3,3}));
         //System.out.println(minSubArrayLen(7, new int[] {2,3,1,2,4,3}));
         //System.out.println(minSubArrayLen(5, new int[] {2,3,1,2,4,3,5}));
    	int[] A = new int[] {1, 4, 5, 8, 10};
    	int[] B = new int[] {6, 9, 15};
    	int[] C = new int[] {2, 3, 6, 6};
    	//System.out.println(solveMinimizeDiffrence_3_Array(A, B, C));
    	
    	/*
    	A : 3
    	B : 11
    	C : 7
    	D : 50
    	
    	A : 11
		B : 13
		C : 17
		D : 100
    	*/
    	//int result[] = solve(2, 3, 5, 5);
    	//int result[] = solve(3, 11, 7, 50);
    	long ms = System.currentTimeMillis();
//    	int result[] = solve(11, 13, 17, 100);
    	long ms2 = System.currentTimeMillis();
    	System.out.println("total time= "+ ((ms2-ms)/60));
//    	for(int i: result)
//    	System.out.println(i+ " ");
    	
    	
    	/*
    	 Input: ar1[] = {1, 4, 5, 7};
            	ar2[] = {10, 20, 30, 40};
            	x = 32      
		Output: 1 and 30

		Input:  ar1[] = {1, 4, 5, 7};
            	ar2[] = {10, 20, 30, 40};
            	x = 50      
		Output:  7 and 40
    	 * 
    	 * 
    	 * 
    	 */
    	int ar1[] = {1, 34, 25, 27};
    	int ar2[] = {10, 20, 30, 40};
    	int k = 100;
    	findPair(ar1, ar2, k);
       
	}
    
        public static int removeDuplicates(int[] nums) {
        	int j = 0;
            int count = 1;
            int spam = 0;
            for(int i = 1; i< nums.length; i++) {
                if(nums[i] == nums[j]) {
                    if(count <2) {
                        count++;
                        j++;
                    }
                    else if(count==2) {
                        nums[i] = Integer.MAX_VALUE;
                        spam++;
                        continue;
                    }
                }
                else {
                	if(spam>0) {
                		j = i;
                	}
                	else
                		j++;
                    count=1;
                }
            }
            Arrays.sort(nums);
            for(int i=0; i<=j; i++)
                System.out.println(nums[i]);      //[0,1,1,1,1,2,3,3]
            System.out.println("spam="+spam);
            return (nums.length-spam);
        }
        
        public static int minSubArrayLen(int target, int[] nums) {
            int start=0, end=0, maxLen = Integer.MAX_VALUE;
            int sum = 0;
            int sI=-1, eI=-1;

            while(end<nums.length) {
                sum += nums[end];
                end++;
                
                while(sum>= target) {
                	if(sum==target) {
                		if(maxLen >(end-start)) {
                    	maxLen = Math.min(maxLen, end-start);
                    	sI= start;
                    	eI=end;
                		}
                    }
                    sum = sum - nums[start];
                    start++;
                }
            }
            for(int i = sI; i<eI; i++)
            	System.out.print(nums[i] +" ");
            System.out.println();
            System.out.print("min length=");
            return maxLen< Integer.MAX_VALUE ? maxLen : 0;
        }
        
        public static int solveMinimizeDiffrence_3_Array(int[] A, int[] B, int[] C) {
            int i=0,j=0,k=0;
            int min = Math.max(A[i], B[j]);
            min = Math.max(min, C[j]);
            int minA=Integer.MAX_VALUE, minB=Integer.MAX_VALUE, minC=Integer.MAX_VALUE;
            int a=0,b=0,c=0;
            
            while(i<A.length) {
                int diff = Math.abs(min-A[i]);
                if(minA > diff) {
                    a=A[i];
                    minA= diff;
                }
                i++;
            }
            while(j<B.length) {
                int diff = Math.abs(min-B[j]);
                if(minB > diff) {
                    b=B[j];
                    minB= diff;
                }
                j++;
            }
            while(k<C.length) {
                int diff = Math.abs(min-C[k]);
                if(minC > diff) {
                    c=C[k];
                    minC = diff;
                }
                k++;
            }
            System.out.println("min= "+min +", minA= "+minA +", minB= "+minB +", minC= "+minC);
            System.out.println("a= "+a +", b= "+b +", c= "+c);
            System.out.println("Math.max(c, Math.max(a, b))= "+ Math.max(c, Math.max(a, b)));
            System.out.println("Math.min(c, Math.min(a, b))= "+ Math.min(c, Math.min(a, b)));
            int result = Math.max(c, Math.max(a, b)) - Math.min(c, Math.min(a, b));
            return result;
        }

        public static int[] solve(int A, int B, int C, int D) {
	        int result[] = new int[D];
	        int index = 0;
	        Set<Double> res = new HashSet<>();
	        double c = 1;
	        
	        Set<Double> set = new HashSet<>();
	        set.add((double) A); set.add((double) B); set.add((double) C);
	        while(index<D){
	            if(set.contains(c)){
	            	result[index++] = (int)c;
	            	res.add(c);
	                c++;
	                continue;
	            }
	            else {
	                if(set.contains(c/A) || res.contains(c/A)) {
	                	result[index++] = (int)c;
	                    res.add((double)(int)c);
	                    c++;
	                    continue;
	                }
	                else if(set.contains(c/B) || res.contains(c/B))  {
	                	result[index++] = (int)c;
	                    res.add((double)(int)c);
	                    c++;
	                    continue;
	                }
	                else if(set.contains(c/C) || res.contains(c/C))  {
	                	result[index++] = (int)c;
	                    res.add((double)(int)c);
	                    c++;
	                    continue;
	                }
	            }
	            c++;
	        }
	        return result;
	    }
        
        public static void findPair(int[] a, int[] b, int k) {
        	int minDiff = Integer.MAX_VALUE, n1=0, n2=0;
        	Arrays.sort(a);
        	Arrays.sort(b);
        	int i=0, j=b.length-1;
//        	if(a[a.length-1] < b[b.length-1])
//        		j = b.length-1;
//        	else
//        		j = a.length-1;
        	while(i<a.length && j>=0) {
        		int sum = a[i] + b[j];
        		int diff = Math.abs(k-sum);
        		if(diff < minDiff) {
        			minDiff = diff;
        			n1 = a[i];
        			n2 = b[j];
        		}
        		
        		if(sum < k)
        			i++;
        		else j--;
        	}
        	System.out.println("n1= "+n1 +", n2= "+ n2);
        }
}
