class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:

        bs = {}
        freq = [[] for i in range(len(nums) +1)]

        for n in nums:
            bs[n] = 1 + bs.get(n,0)
        
        for key, value in bs.items():
            freq[value].append(key)
        
        res = []

        for i in range(len(freq)-1,0, -1):
            for num in freq[i]:
                res.append(num)
                if len(res) == k:
                    return res
           
        
        
        
        