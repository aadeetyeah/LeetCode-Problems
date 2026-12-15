class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minLen = Integer.MAX_VALUE;
        for(String s : strs){
            minLen = Math.min(minLen,s.length());
        }

        StringBuilder sb = new StringBuilder("");
        for(int itr1 = 0;itr1<minLen;itr1++){
            for(String s : strs){
                if(s.charAt(itr1) != strs[0].charAt(itr1)){
                    return s.substring(0,itr1);
                }
            }
        }
        return strs[0].substring(0,minLen);
    }
}