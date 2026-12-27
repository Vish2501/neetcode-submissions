class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:

        hm = {}

        for i, n  in enumerate(nums):
            print(n)
            if n in hm:
                return True
            else:
                hm[n] = i

        return False
        