class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:

        hm = defaultdict(int)

        for i,n in enumerate(nums):

                if n in hm:
                    return True
                
                hm[n] +=1
            
        
        print(hm)

        return False

        