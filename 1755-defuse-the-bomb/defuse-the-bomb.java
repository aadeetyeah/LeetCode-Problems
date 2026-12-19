class Solution {
    public int[] decrypt(int[] code, int k) {
        int left = 0,right = 0;
        int result[] = new int[code.length];
        int n = code.length;

        while(right < code.length){
            if(k==0){
                result[right] = 0;
            }
            if(k>0){
                for(int itr1 = 1;itr1<=k;itr1++){
                    result[right]+=code[(right+itr1)%n];
                }
            }
            if(k<0){
                for(int itr1= 1;itr1<=Math.abs(k);itr1++){
                    result[right]+=code[(right+n-itr1)%n];
                }
            }
            right++;
        }
        return result;
    }
}