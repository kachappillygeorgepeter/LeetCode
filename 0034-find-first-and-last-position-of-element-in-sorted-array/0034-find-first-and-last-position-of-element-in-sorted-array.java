// Use binary search to find the start occurrence of the target by moving left whenever the target is found. Then, use binary search again to find the end occurrence by moving right whenever the target is found. Finally, return both positions; if the target is not found, return [-1,-1].
class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int low=0, high=nums.length-1, mid=0;
        int start=-1, end=-1;

        while(low<=high) {
            mid=(low+high)/2;

            if(nums[mid]<target)
                low=mid+1;
            else if(nums[mid]>target)
                high=mid-1;
            else {
                start=mid;
                high=mid-1;
            }
        }

        low=0;
        high=nums.length-1;

        while(low<=high) {
            mid=(low+high)/2;
            if(nums[mid]<target)
                low=mid+1;
            else if(nums[mid]>target)
                high=mid-1;
            else {
                end=mid;
                low=mid+1;
            }
        }

        return new int[]{start,end};
    }
}
