/*                      BRUTE FORCE


Initialize separate arrays to store positive and negative elements.Traverse the input array and separate positive and negative elements into their respective arrays.Reset the indices used to access both arrays.Traverse the original array and place positive elements at even indices and negative elements at odd indices.Return the rearranged array.


class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int posIdx=0, negIdx=0;
        int posNum[]=new int[n/2], negNum[]=new int[n/2];

        for(int num:nums) {
            if(num>-1)
                posNum[posIdx++]=num;
            else
                negNum[negIdx++]=num;
        }
//
   ---     posIdx=0;
   ---     negIdx=0;
   ---     for(int i=0; i<n; i++) {
   ---         if(i%2==0)
   ---             nums[i]=posNum[posIdx++];
   ---         else
   ---            nums[i]=negNum[negIdx++];
        }
 //
        posIdx=0;
        negIdx=0;
        for(int i=0; i<n-1; i+=2) {             // Submit 2: Enhanced this loop
                nums[i]=posNum[posIdx++];
                nums[i+1]=negNum[negIdx++];
        }

        return nums;
    }
}
*/


// No extra arrays or seprate stroing required in this method - YET THE MEMORY IS POOR BUT RUNTIME IS GREAT
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ans[]=new int[nums.length];
        int posIdx=0, negIdx=1;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]<0) {
                ans[negIdx]=nums[i];
                negIdx+=2;
            }
            else {
                ans[posIdx]=nums[i];
                posIdx+=2;
            }
        }

        return ans;
    }
}