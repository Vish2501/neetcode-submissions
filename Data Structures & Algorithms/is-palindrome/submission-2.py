class Solution:
    def isPalindrome(self, s: str) -> bool:
        st = ''
        for c in s:
            if c.isalnum():
                st += c
        print(st)
        print(st[::-1])

        return st.lower() == st[::-1].lower()

        