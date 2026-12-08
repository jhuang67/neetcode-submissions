class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        toRet = []
    
        for i in range(0, len(nums)):
            #since we sorted the array, this starting val would be identical to previous runs
            if i > 0 and nums[i] == nums[i - 1]:
                    continue
            left, right = i + 1, len(nums) - 1
            
            while left < right:
                #duplicate check
                
                tot = nums[left] + nums[i] + nums[right]
                if tot == 0:
                    toRet.append([nums[left], nums[i], nums[right]])

                    #update pointers 
                    curLeft = left
                    curRight = right
                    while nums[curLeft] == nums[left] and left < right:
                        left+=1
                    while nums[curRight] == nums[right] and right > left:
                        right-=1
                elif tot < 0:
                    left += 1
                else:
                    right -= 1

        return toRet
