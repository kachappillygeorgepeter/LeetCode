/*                              BRUTE FORCE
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

//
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
//
*/

public class Solution {
    public int subarraySum(int[] nums, int k) {

        int count=0, sum=0;
        HashMap<Integer, Integer> map=new HashMap<>();
        map.put(0, 1); //To avoid the back calculation of nums[i-1] where i=0
      
        for(int i=0; i<nums.length; i++) {
            sum+=nums[i];
            if(map.containsKey(sum-k))
                count+=map.get(sum-k);
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }

        return count;
    }
}