from collections import defaultdict
class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        hm = defaultdict(list)
        for word in strs:
            freq = [0]*26
            for c in word:
                freq[ord(c) - ord('a')] += 1
            
            hm[tuple(freq)].append(word)  # convert list → tuple

        return list(hm.values())






       

        