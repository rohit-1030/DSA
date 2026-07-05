class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0, maxLen = 0;
        Map<Character, Integer> lastIndex = new HashMap<>();

        for (int r = 0; r < n; r++) {
            char c = s.charAt(r);

            // if char already seen, move left pointer after its last occurrence
            if (lastIndex.containsKey(c)) {
                l = Math.max(l, lastIndex.get(c) + 1);
            }
            
            lastIndex.put(c, r);
            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}