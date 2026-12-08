class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0,right = 0;
        int len = 0;
        Map<Character,Integer> m1 = new HashMap<>();

        while(right< s.length()){
            if(m1.containsKey(s.charAt(right))){
                if(m1.get(s.charAt(right))>=left){
                    left = m1.get(s.charAt(right))+1;
                }
            }
            m1.put(s.charAt(right),right);
            int tLen = right - left +1;
            len = Math.max(len,tLen);
            right++;
        }
        return len;
    }
}