// Step 1: Count frequency of each character
// Step 2: Create buckets
// Step 3: Put characters into their frequency bucket
// Step 4: Build result from highest frequency to lowest
class Solution {
    public String frequencySort(String s) {

        HashMap<Character, Integer> map=new HashMap<>();
        for (char c:s.toCharArray())
            map.put(c, map.getOrDefault(c, 0)+1);

        List<Character> bucket[]= new ArrayList[s.length()+1];
        for (char c:map.keySet()) {
            int freq=map.get(c);
            if (bucket[freq]==null)
                bucket[freq]=new ArrayList<>();
            bucket[freq].add(c);
        }

        StringBuilder result=new StringBuilder();
        for (int i=bucket.length-1; i>=1; i--) {

            if (bucket[i]!=null) {
                for (char c:bucket[i]) 
                    for (int j=0; j<i; j++) 
                        result.append(c);
            }
        }

        return result.toString();
    }
}
