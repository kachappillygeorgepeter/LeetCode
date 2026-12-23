class Solution {
    public boolean search(int[] nums, int target) {
        int start=0, end=nums.length-1;

        while(start<=end) {
            int mid=start+(end-start)/2;

            // (start+end)/2 can cause integer overflow because start + end might exceed the maximum integer value. start + (end-start)/2 avoids that overflow.
            if (nums[mid]==target)
                return true;

            if (nums[start]==nums[mid] && nums[mid]==nums[end]) {
                start++;
                end--;
            }
            // Left Part
            else if(nums[mid]>=nums[start]) {
                if(target>=nums[start] && target<nums[mid])
                    end=mid-1; // move left
                else
                    start=mid+1; // move right
            } 

            // Right part 
            else {
                if(target>nums[mid] && target<=nums[end]) 
                    start=mid+1; // move right
                 else 
                    end=mid-1; // move left
            }
        }

        return false;
    }
}