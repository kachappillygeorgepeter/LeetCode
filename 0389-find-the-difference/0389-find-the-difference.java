class Solution {
    public char findTheDifference(String s, String t) {
        int sumt=0, sums=0;

        for(int i=0; i<s.length(); i++) {
            sums+=s.charAt(i); // Implicit conversion
            sumt+=t.charAt(i);
        }
        sumt+=t.charAt(t.length()-1);

        return (char)(sumt-sums); // Explicit conversion
    }
}