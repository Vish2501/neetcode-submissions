class Solution:
    def minWindow(self, s: str, t: str) -> str:
        if t == "":
            return ""

        countT, win = {}, {}

        for i in t:
            countT[i] = 1 + countT.get(i, 0)
        
        print(countT)

        need, have = len(countT), 0

        res, resLen = [-1,-1], float("infinity")

        l = 0

        for r in range(len(s)):
            c = s[r]
            win[c] = 1 + win.get(c,0)

            if c in countT and win[c] == countT[c]:
                have +=1
            
            while have == need:
                if (r - l + 1) < resLen:
                    res = [l, r]
                    resLen = (r - l + 1)

                win[s[l]] -= 1
                if s[l] in countT and win[s[l]] < countT[s[l]]:
                    have -=1
                
                l+=1
            
        if resLen != float("infinity"):
            return s[res[0]:res[1]+1]
        return ""



        