class Solution {
    public boolean isPalindrome(String s) {

        if (s.length() <=1){
            return true;
        }

        int i = 0; 
        int j = s.length() -1;
        while (i <= j){
            char it;
            do{
                it = s.charAt(i);
                it = Character.toLowerCase(it);
                i++;

                if (i == s.length()){
                    return true;
                }
            }while (!Character.isLetterOrDigit(it));


            
            char jit;
            do{
                jit = s.charAt(j);
                jit = Character.toLowerCase(jit);

                j--;
            }while (!Character.isLetterOrDigit(jit));

            if (it !=jit){
                return false;

            }
        }
        
        return true;
    }
}
