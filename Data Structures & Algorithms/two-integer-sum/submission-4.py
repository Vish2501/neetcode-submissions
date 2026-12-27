class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:

        hm = {}

        for i in range(len(nums)):
            dif = target - nums[i]
            if dif in hm:
                v = hm.get(dif)  
                print(v)
                return [v,i]
            else:
                hm[nums[i]]= i

        return []

        