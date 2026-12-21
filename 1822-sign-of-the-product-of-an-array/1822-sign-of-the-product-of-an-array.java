/*Dint use th3e brute force CUZ The first hint suggests that we can return 0 if we encounter a zero, since the product of any numbers containing zero will always be zero. The second hint highlights the possibility of integer overflow when calculating the actual product. To avoid this, we iterate through the array and maintain a product variable initialized to 1. If we encounter zero, we return 0; if we encounter a negative number, we multiply product by -1 to flip its sign. This way, we can determine whether the overall product is positive or negative without actually calculating it, avoiding integer overflow. 
class Solution {
    public int arraySign(int[] nums) {
        
        int prod=1;
        for(int num:nums) {
            if(num==0)
                return 0;
            if(num<0)  
                prod*=-1;
        }

        return prod;
    }
}*/

//even better
class Solution {
    public int arraySign(int[] nums) {
        int negCount=0;
        for (int num:nums) {
            if(num==0) 
                return 0;
            if(num<0)
                negCount +=1;
        }

        return negCount%2==(0)?1:-1;
    }
}