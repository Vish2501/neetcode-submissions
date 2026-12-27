class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        l,r = 0, len(numbers) -1

        while l<r:
            if(numbers[l] != numbers[r]):
                s = numbers[l] + numbers[r]
                if(s > target):
                    r -= 1
                elif(s< target):
                    l += 1
                else:
                    return [numbers[l],numbers[r]]
            else:
                r-=1
        
        return []
