// Concatenate nums twice. Sort the original array. Convert sorted array into a string. Check if s contains w
import java.util.Arrays;

class Solution {
    public boolean check(int[] nums) {

        StringBuilder s=new StringBuilder(); 
        for(int i=0; i<nums.length; i++) 
            s.append(nums[i]).append("#"); // We use # as a delimiter to separate individual numbers and avoid ambiguity when concatenating multi-digit integers into a string.
        for(int i=0; i<nums.length; i++) 
            s.append(nums[i]).append("#");

        Arrays.sort(nums);
        StringBuilder w=new StringBuilder();
        for (int i=0; i<nums.length; i++)
            w.append(nums[i]).append("#");

        return s.toString().contains(w.toString());
    }
}