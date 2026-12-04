/* We will put all non zero numbers infront of the array, we are also recording the index.
    after this process continue from the index and put all 0s
*/
class Solution {
    public void moveZeroes(int[] nums) {
        int pos=0;
        for(int i=0; i<nums.length; i++)
            if(nums[i]!=0)
                nums[pos++]=nums[i];
        for(int i=pos; i<nums.length; i++)
            nums[i]=0;
    }
}