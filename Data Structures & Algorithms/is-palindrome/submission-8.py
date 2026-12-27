class Solution:
    def isPalindrome(self, s: str) -> bool:
        l,r = 0, len(s) -1

        while l < r:
            while l<r and not self.isalphanum(s[l]):
                l +=1
            while r>l and  not self.isalphanum(s[r]):
                r -= 1
            
            if s[r].lower() != s[l].lower():
                return False
            
            l +=1
            r -= 1
        
        return True


    def isalphanum(self, c):
        return (ord('a') <= c <= ord('z') or
            ord('A') <= c <= ord('Z') or
            ord('1') <= c <= ord('9') )
            
        