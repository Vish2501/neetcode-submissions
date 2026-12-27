class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        n = set(nums)
        print(n)
        length = float("-inf")
        for i in range(len(nums)):
            print(nums[i])
            if nums[i]-1 not in n:
                count = 1
                while nums[i]+count in n:
                    count+=1
                
                length = max(length,count)

        
        return length
