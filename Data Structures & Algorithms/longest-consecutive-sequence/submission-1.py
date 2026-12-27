class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        
        hm = set()

        for i in range(len(nums)):
            hm.add(nums[i])

        length = 0

        for i in nums:

            if i - 1 in hm:
                continue
            else:
                current_num = i
                current_length = 1

                while current_num + 1 in hm:
                    current_num +=1
                    current_length +=1
                
                length = max(length,current_length)
        
        return length




