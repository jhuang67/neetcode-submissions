class Solution:
    def missingNumber(self, nums: List[int]) -> int:
        #initially, we want to check number has been seen ornot
        #hashmap with int, boolean

        #want to search through a range, depending on list size 
        seen = {}

        for num in nums:
            seen[num] = True

        for i in range (len(nums) + 1):
            if i not in seen:
                return i



        