class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:

        hm = set()

        for n in nums:

            if n in seen:
                return True
            
            hm.add(n)
        
        print(hm)

        return False

        