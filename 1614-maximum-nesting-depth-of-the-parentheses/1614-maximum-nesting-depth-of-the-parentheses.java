/*
1. Start.
2. Initialize nestingDepth = 0 to keep track of the current nesting depth.
3. Initialize max = Integer.MIN_VALUE to store the maximum nesting depth found so far.
4. Traverse each character of the string.
5. If the current character is '(':
      Increase nestingDepth by 1 because we have entered a new level of nesting.
6. If the current character is ')':
      Decrease nestingDepth by 1 because we have exited one level of nesting.
7. After processing each character, compare nestingDepth with max.
8. If nestingDepth is greater than max, update max = nestingDepth.
9. After traversing the entire string, return max.
10. End.
 */

class Solution {
    public int maxDepth(String s) {
        
        int nestingDepth=0, max=Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++) {
            char ch=s.charAt(i);
            //if(s.charAt(i)=='(')
            if(ch=='(')
                nestingDepth++;
            //else if(s.charAt(i)==')')
            else if(ch==')')
                nestingDepth--;
            max=Math.max(max, nestingDepth);
            //if(max<nestingDepth)
            //    max=nestingDepth;
        }
        return max;
    }
}