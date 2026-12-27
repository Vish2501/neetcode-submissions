class Solution:
    def search(self, nums: List[int], target: int) -> int:
        #[1,2,3,4] [1,3]
        #[4,1,2,3] [3,1]
        #[3,4,1,2]
        #[2,3,4,1]

        l,r = 0, len(nums) -1 

        while l <=r:
            m = (l+r)//2
            if nums[m] == target:  # ← this!
                return m
    
            if nums[m] > nums[r]:  # left bump
                if nums[l] <= target < nums[m]:
                    r = m - 1
                else:
                    l = m + 1
            else:                  # right bump
                if nums[m] < target <= nums[r]:
                    l = m + 1
                else:
                    r = m - 1
        
        return -1

