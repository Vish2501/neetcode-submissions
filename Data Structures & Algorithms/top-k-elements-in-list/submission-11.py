class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        hm = {}
        n = len(nums)+1
        buck = [[]for i in range(n)]
       
        for i in nums:
            hm[i] = hm.get(i,0) + 1
        print(hm)

        for num, freq in hm.items():
            buck[freq].append(num)

        print(buck)
        res =[]
        for i in range(len(buck)-1,0,-1):
            print(buck[i])
            for n in buck[i]:
                res.append(n)
                if len(res)== k:
                    return res


