class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        Map<Character, Integer> last = new HashMap<>();
        int l = 0;
        for(int r=0; r<s.length(); r++){
            if(last.containsKey(s.charAt(r))){
                l = Math.max(last.get(s.charAt(r))+1, l);
            }
            last.put(s.charAt(r),r);
            res = Math.max(res, r-l+1);

        }
        return res;
        
    }
}
