class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> m1 = new HashMap<>();

        for(int itr1 = 0;itr1<nums.length;itr1++){
            if(m1.containsKey(nums[itr1]) && itr1 != m1.get(nums[itr1])){
                if(Math.abs(itr1 - m1.get(nums[itr1])) <= k){
                    return true;
                }
            }
            m1.put(nums[itr1],itr1);
        }
        return false;
    }
}