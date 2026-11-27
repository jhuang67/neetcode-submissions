class Solution {
    public boolean isPalindrome(String s) {

        if (s.length() <=1){
            return true;
        }

        int i = 0; 
        int j = s.length();
        while (i <= j){
            String it;
            do{
                it = s.substring(i, i + 1).toLowerCase();
                i++;

                if (i == s.length()){
                    return true;
                }
            }while (!Character.isLetterOrDigit(it.charAt(0)));


            
            String jit;
            do{
                jit = s.substring(j-1, j).toLowerCase();

                j--;
            }while (!Character.isLetterOrDigit(jit.charAt(0)));

            if (!it.equals(jit)){
                return false;

            }
        }
        
        return true;
    }
}
