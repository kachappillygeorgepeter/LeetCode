/*class Solution {
    public int maxProduct(int[] nums) {
        
        int currentrentProd=nums[0], maxProd=nums[0];
        for(int i=1; i<nums.length; i++) {
            currentrentProd=Math.max(nums[i], currentrentProd*nums[i]);
            maxProd=Math.max(maxProd, currentrentProd);
        }

        return maxProd;
    }
}
Input
nums=[-2,3,-4]
Output=3
Expected=24

IT CANNOT TELL IF THE NEGATIVE NUMBER WE SAW EARLIER WILL BECOME POSITIVE LATER
*/
class Solution {
    public int maxProduct(int[] nums) {

        int result=Integer.MIN_VALUE;
        for(int n:nums) 
            result=Math.max(result, n);

        int currentMax=1, currentMin=1;

        for(int n:nums) {
            int curentProd=currentMax*n;
            
            currentMax=Math.max(curentProd, Math.max(currentMin * n, n));
            currentMin=Math.min(curentProd, Math.min(currentMin * n, n));
            result=Math.max(result, currentMax);
        }

        return result;        
    }
}
