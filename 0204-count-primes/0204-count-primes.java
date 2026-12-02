/*
                                      TIME LIMIT EXCEEDED

class Solution {
    public int countPrimes(int n) {
        int count=0;
        for(int i=2; i<n; i++)
            if(isPrime(i))
                count++;
        return count;
    }
    boolean isPrime(int n) {
        for(int i=2; i<n; i++)
            if(n%i==0)
                return false;
        return true;
    }
}*/



//                          OPTIMAL SOLUTION
//                                               Sieve of Eratosthenes
//                                                                         O(n loglogn)

/*
1.Assume all numbers are prime.
2.Start from 2, the first prime number.
3.Mark all multiples of 2 as non-prime.
4.Move to the next number that is still marked as prime.
5.Mark all of its multiples as non-prime.
6.Continue until √n.
7.Count all remaining prime numbers.*/
class Solution {

    public int countPrimes(int n) {
        if(n<=1)
            return 0;
        int count=0;
        boolean isprime[]=new boolean[n];
        Arrays.fill(isprime, true);

        for (int i=2; i*i<n; i++) { //traverse untill sqrt(n)
            if (isprime[i]==true) { // i's multiples can't be a prime number
                for (int j=i*i;j<n;j=j+i)
                    isprime[j]=false;
            }
        }

        for (int i=2; i<n; i++) //Count
            if (isprime[i]==true)
                count++;

        return count;

    }

}
