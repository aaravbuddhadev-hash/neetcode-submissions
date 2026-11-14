class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> mapOne = new HashMap<>();
        for (char c : s.toCharArray()) {
            mapOne.put(c, mapOne.getOrDefault(c, 0) + 1);
        }
        HashMap<Character, Integer> mapTwo = new HashMap<>();
        for (char c : t.toCharArray()) {
            mapTwo.put(c, mapTwo.getOrDefault(c, 0) + 1);
        }
        return mapOne.equals(mapTwo);
        
        
    }
}
