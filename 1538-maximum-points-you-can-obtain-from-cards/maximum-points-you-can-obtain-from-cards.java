class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int total_pts = 0;
        for(int point : cardPoints){
            total_pts += point;
        }
        int sumOfNKterms = 0;
        int low = 0;
        int high = n-k;
        for(int i = 0;i<n-k;i++){
            sumOfNKterms+=cardPoints[i];
        }
        int ans = total_pts - sumOfNKterms;
        while(high < n){
            sumOfNKterms-=cardPoints[low];
            sumOfNKterms+=cardPoints[high];
            ans = Math.max(ans,total_pts - sumOfNKterms);
            low++;
            high++;
        }
        
        return ans;
    }
}