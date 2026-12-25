class Solution {
    public int maximumWealth(int[][] accounts) {

        int max=Integer.MIN_VALUE;

        for(int customer[]:accounts) {

            int sum=0;
            for(int cash:customer)
                sum+=cash;

            if(sum>max)
                max=sum;
        }
        
        return max;
    }
}