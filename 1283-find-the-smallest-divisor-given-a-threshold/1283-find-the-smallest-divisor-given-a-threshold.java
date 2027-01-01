/*class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        
        int sum=Integer.MAX_VALUE, divisor=1;
        while(sum>threshold) {
            sum=0;
            for(int num:nums) {
                double d=num/divisor; integer divison bug
                if(d>(int)d)
                    sum+=(int)d+1;
                else
                    sum+=(int)d;
            }
        }

        return sum;
    }
}*/
class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length, l = 1, r = nums[0];
        for(int el : nums) r = Math.max(r, el);


        while(l <= r){
            int m = l + (r - l) / 2;
            long sum = findSum(nums, m, threshold);
            
            if(sum <= threshold) r = m - 1;
            else l = m + 1;

        }

        return l;
    }

    int findSum(int[] nums, int m, int threshold){
        long sum = 0;

        for(int i = 0; i < nums.length; i++){
            sum += (nums[i] + m - 1) / m;
            if(sum > threshold) return (int)sum;
        }

        return (int)sum;

    }
}