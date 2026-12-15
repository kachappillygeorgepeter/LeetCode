class Solution {
    public int myAtoi(String s) {
        
        int index=0, result=0;
        boolean isPos=true;

        //1. WhiteSpace
        while(index<s.length() && s.charAt(index)==' ')
            index++;
        
        //2. Signedness
        if(index<s.length() && s.charAt(index)=='-') {
            index++;
            isPos=false;
        }
        else if(index<s.length() && s.charAt(index)=='+')
            index++;

        //3. Conversion && 4. Rounding
        int limit=isPos?-Integer.MAX_VALUE:Integer.MIN_VALUE;
        int multMin=limit/10;
        while(index<s.length() && s.charAt(index)>='0' && s.charAt(index)<='9') {
            //int digit=s.charAt(index)-'0';
            if(result<multMin)
                return isPos?Integer.MAX_VALUE:Integer.MIN_VALUE;
            result=result*10;

            if(result<limit+(s.charAt(index)-'0'))
                return isPos?Integer.MAX_VALUE:Integer.MIN_VALUE;
            result=result-(s.charAt(index)-'0');

            index++;
        }

        return (isPos)?-result:result;
    }
}




/*
This if statement checks whether adding the next digit will cause an integer overflow.

if (result>Integer.MAX_VALUE/10 || (result==Integer.MAX_VALUE/10 && s.charAt(index)-'0'>(isPos?7:8)))

CONDITION 1
Integer.MAX_VALUE is 2147483647.
Dividing by 10 gives 214748364.
If result is already greater than 214748364, multiplying it by 10 will cause overflow.

CONDITION 2
This handles the case where result is exactly 214748364.
Now we need to check the last digit.
- For positive numbers, the maximum allowed last digit is 7.
- For negative numbers, the maximum allowed last digit is 8.
 */