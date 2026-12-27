class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        st = {}
        for i,n in enumerate(nums):
            
            diff = target - n
            if diff in st:
                return [st[diff], i]
            st[n] = i
            print(st)


       



        