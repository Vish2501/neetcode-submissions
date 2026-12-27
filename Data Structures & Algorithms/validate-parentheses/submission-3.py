class Solution:
    def isValid(self, s: str) -> bool:
        stack = []
        validOpen = {")":"(","}":"{","]":"["}
       
        for c in s:
            if c in validOpen:
                if stack and stack[-1] == validOpen[c]:
                    stack.pop()
                else:
                    return False
            else:
                stack.append(c)

        return True if not stack else False