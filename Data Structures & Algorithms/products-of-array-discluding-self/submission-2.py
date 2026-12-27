class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        
        pre = []
        running = 1
        for i, n  in enumerate(nums):
            pre.append(running)
            running = running * nums[i]
            print("pre:", pre, "num:", nums[i])
        
        suf = [1] * len(nums)
        running = 1
        for i in range(len(nums)-1,-1,-1):
            suf[i] = running
            running = running * nums[i]
            print("suf:", suf, "num:", nums[i])
        
        res =[]
        for i in range(len(nums)):
            res.append(suf[i]*pre[i])



        return res