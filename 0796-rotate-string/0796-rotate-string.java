class Solution {
    public boolean rotateString(String s, String goal) {
        return ((s.length()==goal.length()) && (s+s).contains(goal));
    }
}


/*

let goal=abcde and s1=bcdea
when we do s+s it is = bcdeabcdea here  --> bcdeABCDEa is present hence we are using contains logic

if s was abdce it will never pass the conatins function, the function would just return false

 */