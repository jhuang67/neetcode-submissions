class Solution {
    public int[] productExceptSelf(int[] nums) {
        int sum = 0;

        boolean zeroExist = false;
        boolean doubleZero = false;
        
        for(int n: nums){
            if (n == 0){
                if (zeroExist){
                    doubleZero = true;
                }else{
                    zeroExist = true;
                }
            }
            else{
                if (sum == 0){
                    sum =n;
                } else{
                    sum*=n;

                }
            }

            
        }
        
        if (doubleZero){
            sum = 0;
        }
        for (int i = 0; i <nums.length; i++){
            int update;
            if (nums[i] !=0){
                if (zeroExist){
                    update = 0;
                }
                else{
                    update = sum/nums[i];
                }
            } else{
                update = sum;
            } 
            nums[i] = update;
        }

        return nums;
    }
}  
