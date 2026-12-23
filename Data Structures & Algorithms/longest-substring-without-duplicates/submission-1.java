class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int max=0;
        int l=0;
        for(int r=0;r<s.length();r++){
            char curr=s.charAt(r);
            while(set.contains(curr)){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(curr);
            int len = r-l+1;
            max=Math.max(max,len);
        }
        return max;
        
    }
}
