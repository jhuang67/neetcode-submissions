class Solution:
    def isValid(self, s: str) -> bool:
        
        #based on whatever bracket we have open, if we see a closed bracket that is NOT the same, then leave
        #if it does work, then it could be something like [{}, where curly is satisfied, but now we need to make sure [ is closed? 
        #go thru each val, not sure how i can check the bracket values without it being brute forced
        #sounds exactly like a stack:
        #we get rid of one thing, now we need to look at what came before it (LIFO)

        #need to 

        #psuedocode:

        #hashmap with open and closed bracket 
        brackets = {")": "(", "}": "{", "]":"["}
        stack = []

        for ch in s: 
            
            #if str is closed, -> check if brackets contains this key 
            if ch in brackets:
                #might peek at an empty stack,
                if not stack: 
                    return False

                #last element of stack ()
                temp = stack[-1]
                #peek stack 
                #if it is equal to opened bracket 
                    #pop 
                if temp == brackets[ch]:
                    stack.pop()
                else:
                    return False

            else:
                stack.append(ch)


        ## since u could have something like ((
        return not stack





            


        