class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //Brute force 
        // for each subarray compute the sum and then if the sum equals goal then count

        // Optimal Approach
        // The hint says prefix sum approach
        // [1,1,2,2,3]
        // 2 + 2 = 4
        // 5 + 4 + 3 + 2 + 1 = 15
        // 
        // int[] prefixSum = new int[nums.length];
        // prefixSum[0] = nums[0];
        // for(int i = 1;i< nums.length;i++){
        //     prefixSum[i] = prefixSum[i-1]+nums[i]; 
        // }
        // int count = 0;
        // for(int i = 0;i<prefixSum.length;i++){
        //     int req = goal - nums[i];
            
        //     for(int j = i;j<prefixSum.length;j++){
        //         if(prefixSum[j] <= req){
        //             if(prefixSum[j] == req){
        //                 count++;
        //             }
        //         }else{
        //             break;
        //         }
        //     }
        // }
        // return count;

        // Sliding window approach would be better
        return countAtMost(nums,goal) - countAtMost(nums,goal-1);
        
    }
    public int countAtMost(int[] nums,int target){
        if(target < 0){
            return 0;
        }
        int left = 0;
        int currSum = 0;
        int count = 0;
        for(int right = 0;right < nums.length;right++){
            currSum += nums[right];
            while(currSum > target){
                currSum -= nums[left];
                left++;
            }
            count = count + (right - left + 1);
        }
        return count;
    }
}