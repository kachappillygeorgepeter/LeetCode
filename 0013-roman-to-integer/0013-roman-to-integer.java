// Converted s.length() to len for better runtime
class Solution {
    public int romanToInt(String s) {
        int result=0, len=s.length();;
        for(int i=0; i<len; i++) {
            int current=convertToInt(s.charAt(i));
            if (i+1<len && current<convertToInt(s.charAt(i + 1))) 
                result-=current;
            else
                result+=current;
        }
        return result;
    }

    private int convertToInt(char c) {
        switch(c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
