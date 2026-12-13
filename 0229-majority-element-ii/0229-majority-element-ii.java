/*                              BRUTE FORCE

///
1. Find the max term
2. Make an array for counting with max+1 space
3. Get count
4. Check count and add the elements tht satisfy the condtion of ebign greater than n/3
///
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result=new ArrayList<>();

        ////int max=Integer.MIN_VALUE;                       MEMORY PROBLEM FOR BIG NUMBERS
        for(int i=0; i<nums.length; i++)
            //max=(max<nums[i]?nums[i]:max);
            if(max<nums[i])
                max=nums[i];
        
        int count[]=new int[max+1];
        for(int i:nums)
            count[i]++;///

        Map<Integer, Integer> count=new HashMap<>();
        for(int i=0; i<nums.length; i++)
            count.put(nums[i], count.getOrDefault(nums[i], 0)+1);
            //count.putIfAbsent(nums[i], 0);
            //count.put(nums[i], count.get(nums[i])+1);

        for(int i:count.keySet())
            if(count.get(i)>(nums.length/3))
                result.add(i);

        return result;
    }
}
*/



//takeaway: For a majority threshold of n/k, there can be at most k-1 majority elements.


class Solution {
    public List<Integer> majorityElement(int[] nums) {

        List<Integer> result=new ArrayList<>();

        int count1=0, count2=0, candidate1=0, candidate2= 0;
        for(int i=0; i<nums.length; i++) {
            if(count1==0 && nums[i]!=candidate2) {
                candidate1=nums[i];
                count1++;
            }
            else if(count2==0 && nums[i]!=candidate1) {
                candidate2=nums[i];
                count2++;
            }
            else if(nums[i]==candidate1)
                count1++;
            else if(nums[i]==candidate2)
                count2++;
            else {
                count1--;
                count2--;
            }
        }

        count1=0;
        count2=0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]==candidate1)
                count1++;
            else if(nums[i]==candidate2)
                count2++;
        }

        if(count1>nums.length/3)
            result.add(candidate1);
        if(count2>nums.length/3)
            result.add(candidate2);

        return result;
    }
}
