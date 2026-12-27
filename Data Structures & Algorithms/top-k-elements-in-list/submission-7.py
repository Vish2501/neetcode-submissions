class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        

        buck = [0] * (len(nums)+1)


        for i in nums:
            buck[i] +=1
        
        
        
        res = []
        for n in range(len(buck)-1,-1,-1):
            
            if buck[n] == 0:
                continue
            else:
                res.append(buck[n])
                if len(res) == k:
                    return res
        
        return res