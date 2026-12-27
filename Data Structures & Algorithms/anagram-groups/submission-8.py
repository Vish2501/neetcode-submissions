from collections import defaultdict
class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        hm = defaultdict(list)
        print(ord("a"))
        for s in strs:
            countS = [0]*26
            for c in s:
                countS[ord(c)- ord("a")] +=1
            print(countS)
            
            hm[tuple(countS)].append(s)

        print(hm)
        res = list(hm.values())
        
        return res


        