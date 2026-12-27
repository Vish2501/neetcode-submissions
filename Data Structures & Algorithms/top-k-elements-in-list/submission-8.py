class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        
        count = {}
        buck = [[] for i in range(len(nums)+1)]
        
        for n in nums:
            count[n] = count.get(n, 0) + 1
        print(count)

        for n, freq in count.items():
            buck[n].append(freq)


        res = []
        
        for i in range(len(buck)-1,0,-1):
            for n in buck[i]:
                res.append(n)
                if len(res) == k:
                    return res
            
        