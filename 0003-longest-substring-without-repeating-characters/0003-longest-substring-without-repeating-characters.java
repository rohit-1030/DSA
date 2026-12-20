class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0 ;
        int res = 0;
        Map<Character , Integer> freq = new HashMap<>();

        for(int h = 0 ; h < s.length() ; h++){
            char ch = s.charAt(h);
            if(freq.containsKey(ch)&& freq.get(ch) >= l){
                l = freq.get(ch)+1 ;
            }
            freq.put(ch,h);
            res = Math.max(res , h-l+1);
            }
        return res;
        }        
}
