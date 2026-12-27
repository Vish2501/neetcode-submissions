class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        
        pre = []
        suf = []
        m = 1
        for i,n in enumerate(nums):
            
            pre.append(m)
            m = m*n
        

        m2 = 1
        for i in range(len(nums)-1,-1, -1):
      
            print(nums[i])
            suf.append(m2)
            m2 = m2*nums[i]
        suf = sorted(suf, reverse=True)
        # print(suf)
        res = []
        for i in range(len(nums)):
            res.append(suf[i]*pre[i])

        
        
        print(suf)
        print(pre)
        return res