class Solution {
    public int fib(int n) {
        if(n==0)
            return 0;
        else if(n==1)
            return 1;
        else {
            int a=0, b=1, c=0;
            while(n>=2) {
                c=a+b;
                a=b;
                b=c;
                n--;
            }
            return c;
        }
    }
}