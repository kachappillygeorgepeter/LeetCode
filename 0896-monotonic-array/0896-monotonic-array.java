class Solution {
    public boolean isMonotonic(int[] nums) { 
        boolean incFlag=true;
        boolean decFlag=true;

        for (int i=1; i< nums.length; i++) {

            if (!incFlag && !decFlag) 
                return false;

            if (nums[i]<nums[i-1])
                incFlag=false;
            if (nums[i]>nums[i-1])
                decFlag=false;
        }

        return incFlag || decFlag;        
    }
}