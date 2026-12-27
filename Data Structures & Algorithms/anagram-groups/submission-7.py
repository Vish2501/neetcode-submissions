from collections import defaultdict
class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        hm = defaultdict(list)

        for s in strs:
            countS = {}
            for c in s:
                countS[c] = 1 + countS.get(c,0)
            
            hm[tuple(countS)].append(s)

            res = list(hm.values())
        
        return res


        