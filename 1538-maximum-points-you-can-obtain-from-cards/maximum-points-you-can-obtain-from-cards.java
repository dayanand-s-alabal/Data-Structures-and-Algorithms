class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        // int total_pts = 0;
        
        // int ans1 = 0;
        // int ans2 = 0;
        // for(int i = 0;i<k;i++){
        //     ans1+=cardPoints[i];
        // }
        // for(int i = n-k;i<n;i++){
        //     ans2+=cardPoints[i];
        // }
        
        // return ans1>ans2?ans1:ans2;
        int total_pts = 0;
        for(int num : cardPoints){
            total_pts+=num;
        }
        int sumOfNK = 0;
        for(int i = 0;i<n-k;i++){
            sumOfNK+=cardPoints[i];
        }
        int ans = total_pts - sumOfNK;
        for(int i = 0;i<k;i++){
            sumOfNK-=cardPoints[i];
            sumOfNK+=cardPoints[n-k+i];
            ans = Math.max(ans, total_pts-sumOfNK);
        }
        return ans;
    }
}