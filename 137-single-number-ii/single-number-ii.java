class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for(int i = 0;i<=31;i++){
            int count = 0;
            for(int j = 0;j<nums.length;j++){
                if((nums[j] & (1<<i)) != 0 ){
                    count++;
                }
            }
            if(count%3 == 1){
                res = res | (1<<i);
            }
        }
        return res;
    }
}