/*
Initialize separate arrays to store positive and negative elements.Traverse the input array and separate positive and negative elements into their respective arrays.Reset the indices used to access both arrays.Traverse the original array and place positive elements at even indices and negative elements at odd indices.Return the rearranged array.*/

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int posIdx=0, negIdx=0;
        int posNum[]=new int[n], negNum[]=new int[n];

        for(int num:nums) {
            if(num>-1)
                posNum[posIdx++]=num;
            else
                negNum[negIdx++]=num;
        }

        posIdx=0;
        negIdx=0;
        for(int i=0; i<n; i++) {
            if(i%2==0)
                nums[i]=posNum[posIdx++];
            else
                nums[i]=negNum[negIdx++];
        }

        return nums;
    }
}