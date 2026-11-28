class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        #brute force would be 2 hashmaps that have both, 
        #but in the second loop to move data to a hashmap, you can say (if first hashmap doesnt contain this key, then return false)

        if len(s) != len(t):
            return False
        
        counts ={}

        for ch in s:
            counts[ch] = counts.get(ch, 0) + 1
        
        counts2 = {}

        for ch in t:
            counts2[ch] = counts2.get(ch, 0) + 1
          

        
        return counts == counts2
        