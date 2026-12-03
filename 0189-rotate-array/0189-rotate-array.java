/*                          HELL NAHHH DUDEEEEEEEEEEEEEEEEEEEE
class Solution {
    public void rotate(int[] nums, int k) {
        int len=nums.length, pos=0;
        int ans[]=new int[len];

        for(int i=len-k; i<len; i++)             //k can go negative this                         EDIT: Should use k modulo method
            ans[pos++]=nums[i];
        for(int i=0; i<len-k; i++)
            ans[pos++]=nums[i];

        for(int i=0; i<len; i++)
            nums[i]=ans[i];
    }
}*/

//Inplace approach
class Solution {
    public void rotate(int[] nums, int k) {


        k=k%nums.length; 
        //The modulo operator (%) gives the remainder after division, which in this problem removes unnecessary full rotations when k is larger than the array's length. Rotating an array by its full length brings every element back to its starting spot, so rotating a 7-element array 10 times produces the exact same result as rotating it 3 times (10 % 7 = 3). Adding k = k % nums.length shrinks k down to a valid index range (0 to nums.length - 1), which saves extra work and prevents out-of-bounds crashes when accessing k - 1.



        reverse(nums, 0, nums.length-1);  // Reverse entire array
        reverse(nums, 0, k-1);            // Reverse k pos
        reverse(nums, k, nums.length-1);  // Reverse rest
    }

    void reverse(int nums[], int startIndex, int lastIndex) {
        int temp;
         while (startIndex<lastIndex) {
            temp=nums[startIndex];
            nums[startIndex]=nums[lastIndex];
            nums[lastIndex]=temp;
            startIndex++;
            lastIndex--;
        }
    }
}