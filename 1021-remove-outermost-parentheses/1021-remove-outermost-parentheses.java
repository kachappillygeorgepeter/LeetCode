class Solution {
    public String removeOuterParentheses(String s) {

        StringBuilder result=new StringBuilder();
        int count=0;

        for(char ch:s.toCharArray()) {
            if(ch=='(') {
                /*if(count>0)
                    result.append(ch);
                count++;*/
                if(count++>0)
                    result.append(ch);
            } 
            else { //ch==')'
                /*count--;
                if(count>0) 
                    result.append(ch);*/
                if(--count>0) 
                    result.append(ch);
            }
        }

        return result.toString();
    }
}