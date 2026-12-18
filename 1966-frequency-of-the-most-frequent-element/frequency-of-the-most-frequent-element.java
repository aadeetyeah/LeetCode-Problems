class Solution {
    public int maxFrequency(int[] nums, int k) {
        int left = 0,right = 0;

        long sum = 0;
        int freq = 0;
        Arrays.sort(nums);

        while(right < nums.length){
            sum+=nums[right];

            while((long)nums[right]*(right-left+1) > sum+k){
                sum-=nums[left];
                left++;
            }    
            freq = Math.max(freq,right-left+1);
            right++;
        }
        return freq;
    }
}