class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [1] * n

        print(f"Input: {nums}\n")

        # Pass 1: prefix
        prefix = 1
        for i in range(n):
            res[i] = prefix
            prefix *= nums[i]
            print(f"Prefix pass  i={i} | res={res} | prefix now={prefix}")

        print()

        # Pass 2: suffix
        suffix = 1
        for i in range(n - 1, -1, -1):
            res[i] *= suffix
            suffix *= nums[i]
            print(f"Suffix pass  i={i} | res={res} | suffix now={suffix}")

        print(f"\nOutput: {res}")
        return res