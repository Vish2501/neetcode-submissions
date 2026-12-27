class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        l = 0 
        seen = set()
        m = 0
        longest = 0
        for r in range(len(s)):
            
            while s[r] in seen:
                seen.remove(s[l])
                l = r
                m = 0
        
            seen.add(s[r])
            m += 1
            longest = max(longest,m)
        
        return longest
