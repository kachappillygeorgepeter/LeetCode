/*                                      BRUTE FORCE     
1.Traverse the array from right to left and find the first element that is smaller than the element next to it.
2.Find the smallest element on its right that is greater than it.
3.Swap these two elements.
4.Find the correct position for the element
5.If no such element is found(already in last permuation), reverse the entire array(get the first permuation).        
*/
class Solution {
    public void nextPermutation(int[] nums) {
        
        int breakingPoint=0;
        boolean lastPermutation=true;
        for(int i=nums.length-1; i>0; i--)
            if(nums[i]>nums[i-1]) {
                breakingPoint=i-1;
                lastPermutation=false;
                break;
            }
            
        if(!lastPermutation) {
            for(int i=nums.length-1; i>breakingPoint; i--)
            if(nums[i]>nums[breakingPoint]) {
                swap(nums, breakingPoint, i);
                break;
            }
            int left=breakingPoint+1;
            int right=nums.length-1;
            while(left<right)
                swap(nums, left++, right--);
        }

        else {
            for(int i=0; i<nums.length/2; i++)
                swap(nums, i, nums.length-i-1);
        }
    }

    void swap(int nums[], int i, int j) {
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}