class Solution:
    def search(self, nums: List[int], target: int) -> int:
        #[1,2,3,4]
        #[4,1,2,3]
        #[3,4,1,2]
        #[2,3,4,1]

        l,r = 0, len(nums) -1 

        while l <=r:
            m = (l+r)//2
            print(m)
            if(nums[m] == target):
                return m
            elif(nums[m] > nums[r]):
                l = m+1
            else:
                r = m - 1
        
        return -1

