/*
1.Create an empty HashSet to store unique elements.
2.Initialize a pointer ptr = 0 to track where the next unique element should be placed.
3.Traverse the array from left to right.
4.For each element:
- Try to add it to the HashSet using set.add().
- If add() returns true, the element is new (not a duplicate).
- Place that element at nums[ptr] and increment ptr.
- If it returns false, skip the element because it is already present.
5.Return ptr(it is k), which represents the number of unique elements. */
class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int ptr=0;
        for(int i=0; i<nums.length; i++) {
            if(set.add(nums[i]))
               nums[ptr++]=nums[i]; 
        }
        return ptr;
    }
}