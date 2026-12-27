class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:

        pre = []
        running = 1

        for num in nums:
            running *= num
            pre.append(running)

        