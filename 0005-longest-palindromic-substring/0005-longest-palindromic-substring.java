//                                  BRUTE FORCE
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

//Manacher's Algorithm is an optimal \(O(n)\) time algorithm for LeetCode 5 – Longest Palindromic Substring.
//Unlike Expand Around Center, which can take \(O(n^2)\), Manacher's Algorithm avoids repeatedly checking the same characters by using previously calculated palindrome information.