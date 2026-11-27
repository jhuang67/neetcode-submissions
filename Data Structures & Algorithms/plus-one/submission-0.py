class Solution:
    def plusOne(self, digits: List[int]) -> List[int]:

        for i in range(len(digits) - 1, -1, -1):
            
            if digits[i] != 9:
                digits[i] +=1
                return digits
            else:
                digits[i] = 0

            
        #case if all 9s, then extra slot is added to the left 
          
            
        
        return [1] + digits;



        
            




        