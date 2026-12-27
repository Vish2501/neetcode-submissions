class Solution:
    def maxArea(self, heights: List[int]) -> int:
        l,r = 0, len(heights)-1
        maxi = 0
        while l < r:
            vol = min(heights[l],heights[r]) * (r-l)
            maxi = max(maxi, vol)

            if(heights[l] < heights[l+1]):
                l+=1
            elif(heights[r] < heights[r-1]):
                r-=1
            else:
                break
        return maxi

