class Solution {
    public int characterReplacement(String s, int k) {
        int[] res=new int[26];
        int left=0;
        int maxFreq=0;
        int len=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            res[ch-'A']++;
            maxFreq=Math.max(maxFreq,res[ch-'A']);

            int window=right-left+1;
            if(window-maxFreq>k){
                res[s.charAt(left)-'A']--;
                left++;
            }
            len=Math.max(len,right-left+1);
        }
        return len;

        
    }
}
