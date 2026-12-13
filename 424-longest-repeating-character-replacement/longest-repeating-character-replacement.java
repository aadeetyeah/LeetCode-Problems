class Solution {
    public int characterReplacement(String s, int k) {
        int maxFreq = 0;
        int len = 0;
        int left = 0;
        int right = 0;
        Map<Character,Integer> m1 = new HashMap<>();

        while(right < s.length()){
            m1.put(s.charAt(right),m1.getOrDefault(s.charAt(right),0)+1);
            maxFreq = Math.max(maxFreq,m1.get(s.charAt(right)));
            if(right-left+1-maxFreq > k){
                m1.put(s.charAt(left),m1.get(s.charAt(left))-1);
                if(m1.get(s.charAt(left))==0){
                    m1.remove(s.charAt(left));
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