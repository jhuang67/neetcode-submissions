class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        best = 0

        seen = set()
        left = 0
        for right in range(len(s)):
           
            #shrink if necessary 
            while s[right] in seen:
                seen.remove(s[left])
                left+=1


            seen.add(s[right])
            best = max (best, right - left + 1)


        return best
