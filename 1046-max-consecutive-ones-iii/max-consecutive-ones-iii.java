class Solution {
    public int longestOnes(int[] nums, int k) {
        int zeros = 0;
        int left = 0, right = 0;
        int len = 0;

        while(right < nums.length){
            if(nums[right] == 0)
                zeros++;
            
            if(zeros > k){
                if(nums[left] == 0){
                    zeros --;
                }
                left++;
            }else{
                len = Math.max(len,right-left+1);
            }
            right++;
        }
        return len;
    }
}