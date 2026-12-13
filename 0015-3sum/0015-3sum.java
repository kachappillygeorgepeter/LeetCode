/*
1. Sort the given array in ascending order.
2. Create an empty list to store the result.
3. Run a loop from the first element to the third-last element.
4. If the current element is the same as the previous element, skip it to avoid duplicate triplets.
5. Set two pointers: one just after the current element and the other at the last element.
6. Calculate the sum of the three elements at the current index and the two pointers.
7. If the sum is greater than 0, move the right pointer one step left.
8. If the sum is less than 0, move the left pointer one step right.
9. If the sum is equal to 0:
   - Add the triplet to the result list.
   - Move both pointers one step towards each other.
   - Skip duplicate elements from both sides to avoid duplicate triplets.
10. Repeat until the two pointers meet.
11. Return the result list containing all unique triplets whose sum is zero. */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result=new ArrayList<>();

        for(int i=0; i<nums.length-2; i++) {

            if(i>0 && nums[i]==nums[i-1])
                continue;

            int j=i+1;
            int k=nums.length-1;
            while(j<k) {
 //               int sum=nums[i]+nums[j]+nums[k];
                if(nums[i]+nums[j]+nums[k]>0)
                    k--;
                else if(nums[i]+nums[j]+nums[k]<0)
                    j++;
                else {
                    result.add(Arrays.asList(nums[i], nums[j++], nums[k--]));
                    while(j<k && nums[j]==nums[j-1])
                        j++;
                    while(j<k && nums[k]==nums[k + 1])
                        k--;
                }
            }
        }

        return result;
    }
}