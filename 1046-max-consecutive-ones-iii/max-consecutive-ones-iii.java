// class Solution {
//     public int longestOnes(int[] nums, int k) {
//         int low = 0;
//         int n = nums.length;
//         int maxCount = 0;
//         int zeroCount = 0;
//         int high = 0;
//         int count = 0;
//         while(high < n && low < n){
//             if(nums[high] == 0){
//                 if(zeroCount < k){
//                     zeroCount++;
//                     high++;
//                     count++;
//                 }else{
//                     if(nums[low] == 0){
//                         zeroCount--;
//                         count--;
//                         low++;
//                     }else{
//                         count--;
//                         low++;
//                     }
//                 }
//             }
//             while(high < n && nums[high] == 1){
//                 count++;
//                 high++;
//             }
//             maxCount = Math.max(maxCount, count);
//         }
//         return maxCount;
//     }
// }

class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0;
        int n = nums.length;
        int maxCount = 0;
        int zeroCount = 0;

        for(int high = 0; high < n; high++) {

            if(nums[high] == 0) {
                zeroCount++;
            }

            while(zeroCount > k) {
                if(nums[low] == 0) {
                    zeroCount--;
                }
                low++;
            }

            maxCount = Math.max(maxCount, high - low + 1);
        }

        return maxCount;
    }
}