from collections import Counter
class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:


        count = Counter(nums)

        n = sorted(count.keys(), key=lambda x: -count[x])
        
        return n[0:k]