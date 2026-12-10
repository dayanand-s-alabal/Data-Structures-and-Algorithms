// Bitwise Approach
// class Solution {
//     public int singleNumber(int[] nums) {
//         int res = 0;
//         for(int i = 0;i<=31;i++){
//             int count = 0;
//             for(int j = 0;j<nums.length;j++){
//                 if((nums[j] & (1<<i)) != 0 ){
//                     count++;
//                 }
//             }
//             if(count%3 == 1){
//                 res = res | (1<<i);
//             }
//         }
//         return res;
//     }
// }

// Sorting approach
// class Solution{
//     public int singleNumber(int[] nums){
//         Arrays.sort(nums);
//         for(int i = 1;i<nums.length;i=i+3){
//             if(nums[i] != nums[i-1]){
//                 return nums[i-1];
//             }else if(nums[i+1] != nums[i]){
//                 return nums[i+1];
//             }
//         }
//         return nums[nums.length-1];
//     } 
// }

// Optimal Big Bucket Approach
class Solution{
    public int singleNumber(int[] nums){
        int ones = 0;
        int twos = 0;
        for(int num : nums){
            ones = (ones ^ num)&(~twos);
            twos = (twos ^ num)&(~ones);
        }
        return ones;
    }
}