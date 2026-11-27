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

            
            // System.out.println(n + " " + sum);
        }
        
        if (doubleZero){
            sum = 0;
        }
        // System.out.println();
        for (int i = 0; i <nums.length; i++){
            int update;
            if (nums[i] !=0){
                if (zeroExist){
                    update = 0;
                    // System.out.println("poop");
                }
                else{
                    update = sum/nums[i];
                }
            } else{
                update = sum;
            } 
            nums[i] = update;
            // System.out.println("i " + i + " " + nums[i]);
        }

        return nums;
    }
}  
