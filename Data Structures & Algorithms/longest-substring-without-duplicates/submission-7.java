class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> seen = new HashMap<>();
        int max = 0;
        int l = 0;
        for(int r=0; r<s.length();r++){
            if(seen.containsKey(s.charAt(r))){
                l = Math.max(seen.get(s.charAt(r))+1, l);
            }
            seen.put(s.charAt(r), r);
            max = Math.max(max,r-l+1);
        }
        

        return max;
    }
}
