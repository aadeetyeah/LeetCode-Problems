class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0,right = 0;
        double max1= Integer.MIN_VALUE, avg = 0;
        int sum = 0;

        while(right < nums.length){

            sum+=nums[right];
            
            if(right-left+1 > k){
                sum-=nums[left];
                left++;
            }
            if(right-left+1 == k){
                avg = (double)sum/k;
                max1 = Math.max(max1,avg);
            }
            right++;
        }
        return max1;
    }
}