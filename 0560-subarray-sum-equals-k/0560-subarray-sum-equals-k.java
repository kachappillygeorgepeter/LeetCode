class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int count=0;
        for(int i=nums.length-1; i>=0; i--) {
            int sum=0;

            for(int j=i; j<nums.length; j++) {
                sum+=nums[j];
                if(sum==k)
                    count++;
            }
        }

        return count;
    }
}

/*
1 2 3 4 5
1 2 3 4
1 2 3
1 2
1

2 3 4 5
2 3 4
2 3
2

3 4 5 
3 4
3

4 5
4 

5


If i make a loop tht can pass through all elements like this, should be fine ig. It des have all subarrays 


GPT:For an array of size n, the total number of non-empty contiguous subarrays is
            (n*(n+1))/2
*/