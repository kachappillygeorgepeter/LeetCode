class Solution {
    public String longestPalindrome(String s) {
        String ans="";

        for(int left=0; left<s.length(); left++) {
            for(int right=s.length()-1; right>=left; right--) {
                if(isPalindrome(s.substring(left, right+1))==true && s.substring(left, right+1).length()>ans.length())
                    ans=s.substring(left, right+1);
            }
        }

        return ans;
    }
    
    boolean isPalindrome(String s) {
        int left=0, right=s.length()-1;
        while(left<=right)
            if(s.charAt(left++)!=s.charAt(right--))
                return false;
        return true;
    }
}