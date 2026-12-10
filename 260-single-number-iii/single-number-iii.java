class Solution {
    public int[] singleNumber(int[] nums) {
        // if(nums.length <= 2){
        //     return nums;
        // }
        // int diff = 0;
        // for(int num : nums){
        //     diff^=num;
        // }
        // diff&=-diff;
        // int[] ret = {0,0};
        // for(int num : nums){
        //     if((num & diff) == 0){
        //         ret[0]^=num;
        //     }else{
        //         ret[1]^=num;
        //     }
        // }
        // return ret;
        long xorr = 0;
        for(int num : nums){
            xorr ^= num;
        }
        int rightMost = (int)(xorr & -xorr);
        int b1 = 0,b2 = 0;
        for(int num : nums){
            if((num & rightMost) != 0){
                b1^=num;
            }else{
                b2^=num;
            }
        }
        return new int[]{b1,b2};
    }
}