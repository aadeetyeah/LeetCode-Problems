class Solution {
    public int numberOfSubstrings(String s) {
        Map<Character,Integer> m1 = new HashMap<>();

        int count = 0;
        int ind = 0;

        for(int itr1 = 0;itr1<s.length();itr1++){
            m1.put(s.charAt(itr1),itr1);
            if(m1.containsKey('a') && m1.containsKey('b') && m1.containsKey('c')){
                ind = Math.min(m1.get('a'),Math.min(m1.get('b'),m1.get('c')));       
                count+=ind+1;
            }
        }
        return count;
    }
}