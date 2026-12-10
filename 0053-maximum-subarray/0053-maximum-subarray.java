//Kadane's Algorithm
/*
1. Initialize `currentSum` and `maxSum` with the first element of the array.
2. Traverse the array starting from the second element.
3. For each element, decide whether to:
   - Start a new subarray from the current element.
   - Add the current element to the previous subarray.
4. Update `currentSum` with the maximum of these two choices.
5. Compare `currentSum` with `maxSum` and update `maxSum` if the current sum is greater.
6. Repeat until all elements have been traversed.
7. Return `maxSum` as the maximum subarray sum. */
class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum=nums[0], maxSum=nums[0];
        for(int i=1; i<nums.length; i++) {
            currentSum=Math.max(nums[i], currentSum+nums[i]);
            maxSum=Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
