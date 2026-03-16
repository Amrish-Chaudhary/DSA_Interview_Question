class FindLargestOddNumFromStringNumber {    
    public String largeOddNum(String s) {
    	int lastIndex = -1;
        for(int i = s.length()-1; i>=0; i--) {
        	if((s.charAt(i)-'0') %2 ==1) {
        		lastIndex = i;
        		break;
        	}
        }
        if(lastIndex == -1)
        return " ";
        else
        {
        	int first = 0;
        	String result = s.substring(first, lastIndex+1);
        	while(first<result.length() && result.charAt(first)=='0')
        		first++;
        	return result.substring(first);
        }

    }
    public static void main(String[] args) {
		System.out.println(new FindLargestOddNumFromStringNumber().largeOddNum("0214638").equals("21463"));
	}
}