class Solution:
    def maxArea(self, heights: List[int]) -> int:
        greatest = 0 

        left, right = 0, len(heights) - 1

        while left < right:

            if min(heights[left], heights[right]) * (right - left) > greatest:
                greatest = min(heights[left], heights[right]) * (right - left)
            #move pointers inwards 
            if heights[left] < heights[right]:
                left+=1
            elif heights[right] < heights[left]:
                right-=1
            #if equal height 
            else:
                left+=1
                right-=1


        return greatest