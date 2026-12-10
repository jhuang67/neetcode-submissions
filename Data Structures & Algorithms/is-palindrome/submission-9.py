class Solution:
    def isPalindrome(self, s: str) -> bool:
        start = 0
        end = len(s) - 1
        
        while start < end:
            # only look at characters (and ensure bounds)
            while not s[start].isalnum() and start < end:
                start+=1
            while not s[end].isalnum() and end > start:
                end-=1
            # ensure bounds, then compare characters 
            if start <= end and s[start].lower() != s[end].lower():
                return False
                
            start+=1
            end-=1
        return True
