class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lSum = 0;
        int rSum = 0;
        int max = 0;
        int rIndex = cardPoints.length-1;

        for(int itr1=0;itr1<k;itr1++){
            lSum+=cardPoints[itr1];
        }
        max = lSum;

        for(int itr1=k-1;itr1>=0;itr1--){
            lSum-=cardPoints[itr1];
            rSum+=cardPoints[rIndex];
            max = Math.max(max,lSum+rSum);
            rIndex--;
        }
        return max;
    }
}