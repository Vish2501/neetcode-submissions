class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        res =  defaultdict(list)

        for s in strs:
            L = list(s)
            L.sort()
            
            
            res[tuple(L)].append(s)

        print(res.values())
        

        return list(res.values())