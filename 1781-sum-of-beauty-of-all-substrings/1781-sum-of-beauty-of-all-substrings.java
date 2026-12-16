//We iterate through the string, considering every possible starting index and expanding the substring one character at a time. For each substring, we maintain a frequency array to count how many times each character appears. We then find the maximum and minimum non-zero character frequencies, calculate their difference (beauty), and add it to the total sum. Finally, we return the sum of beauties of all substrings.
class Solution {
    public int beautySum(String s) {
        int beautySum=0;
        for (int i=0; i<s.length(); i++) {
            int[] freq=new int[26];
            for (int j=i; j<s.length(); j++) {
                freq[s.charAt(j)-'a']++;
                int maxCount=Integer.MIN_VALUE;
                int minCount=Integer.MAX_VALUE;
                for (int k=0; k<26; k++) {
                    if (freq[k]>0) {
                        maxCount=Math.max(maxCount, freq[k]);
                        minCount=Math.min(minCount, freq[k]);
                    }
                }

                beautySum+=maxCount-minCount;
            }
        }

        return beautySum;
    }
}
