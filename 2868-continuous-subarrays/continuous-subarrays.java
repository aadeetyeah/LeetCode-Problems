class Solution {
    public long continuousSubarrays(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        long count = 0;

        int right = 0,left = 0;
        while(right<nums.length){
            min = Math.min(min,nums[right]);
            max = Math.max(max,nums[right]);

            if(max-min>2){
                left = right;
                min = nums[left];
                max = nums[left];

                while(left-1>=0 && Math.abs(nums[left-1]-nums[right])<=2){
                    min = Math.min(min,nums[left-1]);
                    max = Math.max(max,nums[left-1]);
                    left--;
                }
            }
            count= count+right-left+1;
            right++;
        }
        return count;
    }
}