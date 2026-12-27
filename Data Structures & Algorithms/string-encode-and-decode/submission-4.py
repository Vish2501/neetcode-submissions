class Solution:

    def encode(self, strs: List[str]) -> str:
        res = ""

        for s in strs:
            res += str(len(s)) + "#" + s
        
        print(res)

        return res

    # 4#neet4#code4#love3#you
    def decode(self, s: str) -> List[str]:
        i, res = 0, []

        while i < len(s):
            j = i + 1
            length = int(s[i:j])
            print(length)
            while s[j] != "#":
                j+=1
            
            st = s[j+1: length + j+1]

            i = length + j +1
            print(st)

            res.append(st)

        
        return res



        



