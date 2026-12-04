/*//Approach --> Store in hashset -> check in hashset 
class Solution {
    public int missingNumber(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int num:nums)
            set.add(num);
        for(int i=0; i<=nums.length; i++)
            if(!set.contains(i))
                return i;
        return -1;
    }
}*/

//  Using Sum formula
class Solution {
    public int missingNumber(int[] nums) {
       int n=nums.length;
       int obtainedSum=0;
       int actualSum=n*(n+1)/2;
       for(int num:nums)
            obtainedSum+=num;
        return actualSum-obtainedSum;
    }
}