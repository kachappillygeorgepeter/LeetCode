// We will use a technique in which we will keep on incrementing count until we reach a 0
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0, max=0;
        for(int num:nums) {
            if(num==0) {
                if(count>max)
                    max=count;
                count=0;
            }
            else
                count++;
        }
        return (max>count)?max:count;
    }
}