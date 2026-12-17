/*          FUN APPROACH --- WASTE FO TIME BUT FUN 
        NEEDS SOME MORE FIXES

class Solution {
    public int[] plusOne(int[] digits) {
        
        String dig="0";
        for(int digit:digits)
            dig+=digit;

        dig=String.valueOf(Integer.parseInt(dig)+1); //"123"->123->124->"124"

        int i=0;
        for(char d:dig.toCharArray()) 
        digits[i++]=d-'0';

        return digits;
    }
}
*/

class Solution {
    public int[] plusOne(int[] digits) {

        for (int i=digits.length-1; i>= 0; i--) {
            if (digits[i]<9) {
                digits[i]++;
                return digits;
            }
            digits[i]=0;
        }

        int[] digits2=new int[digits.length+1];
        digits2[0]=1;
        return digits2;
    }
}