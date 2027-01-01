class Solution {
    //worst case O(n * n)
    public int[] maxSlidingWindow(int[] nums, int k) {
        // int left = 0;
        // int[] ret = new int[nums.length-k+1];
        // int index = 0;
        // if(k == 1){
        //     return nums;
        // }
        // // ret[0] = Integer.MIN_VALUE;
        // // for(int i = 0;i<k;i++){
        // //     ret[0] = Math.max(ret[0],nums[i]);
        // // }
        // for(int right = k-1;right < nums.length;right++){
        //     left = right-k+1;
        //     int max = Integer.MIN_VALUE;
        //     while(left<=right){
        //         max = Math.max(max,nums[left++]);
        //     }
        //     ret[index++] = max;
        // }
        // return ret;

        // Optimal Approach using Deque
        Deque<Integer> queue = new ArrayDeque<>();
        int result[] = new int[nums.length - k + 1];
        int index = 0;
        for(int i = 0;i<nums.length;i++){
            while(!queue.isEmpty() && queue.peekFirst() <= i-k){
                queue.pollFirst();
            }
            while(!queue.isEmpty() && nums[queue.peekLast()] < nums[i]){
                queue.pollLast();
            }
            queue.offerLast(i);
            if(i >= k - 1){
                result[index++] = nums[queue.peekFirst()];
            }

        }
        return result;
    }
}