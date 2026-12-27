class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)

        pre = []
        res = [1]*n
        suf = []

        m = 1
        for i in range(n):
            pre.append(m)
            m *= nums[i]
        
        print(pre)
        m=1
        for i in range(n-1,-1,-1):
            suf.append(m)
            m *= nums[i]
            res[i]= suf[i]*pre[i]
        
        return res

