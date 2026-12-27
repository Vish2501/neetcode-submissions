class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        
        hm ={}

        for i in range(len(nums)):
            dif = target - nums[i]

            if dif in hm:
                return [ hm[dif], i]
            
            hm[nums[i]] = i
        
