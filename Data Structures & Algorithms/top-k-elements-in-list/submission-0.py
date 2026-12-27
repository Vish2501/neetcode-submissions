class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:

        bs = {}

        for n in nums:
            bs[n] = 1 + bs.get(n,0)
           
        arr = []
        for k, v in bs.items():
            arr.append([v,k])
        arr.sort()
        
        res = []
        while len(res) < k:
            res.append(arr.pop()[1])
        return res
        
        
        