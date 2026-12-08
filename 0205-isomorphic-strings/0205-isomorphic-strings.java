/*
1. Create a HashMap to store character mappings from s to t.
2. Iterate through both strings and map each character of s to its corresponding character in t.
3. If a character already exists in the map, check whether its mapping matches. If not, return false.
4. Create a HashSet to store the values of the HashMap.
5. Iterate through the map values and check for duplicates. If a duplicate exists, return false.
6. If all checks pass, return true. */

class Solution {
    public boolean isIsomorphic(String s, String t) {
        
        Map<Character, Character> map=new HashMap<>();

        for(int i=0; i<s.length(); i++) {
            if(!map.containsKey(s.charAt(i)))
                map.put(s.charAt(i), t.charAt(i));
            else 
                if(map.get(s.charAt(i))!=t.charAt(i))
                    return false;
        }

        Set<Character> set=new HashSet<>();
        for(Character val:map.values()) {
            if(!set.add(val))
                return false;
        }
        return true;
    }
}