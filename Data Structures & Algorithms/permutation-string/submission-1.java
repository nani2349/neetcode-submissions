class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] freq1 = new int[26];
        int[] freq2=new int[26];
        for(int i=0;i<s1.length();i++){
            char ch = s1.charAt(i);
            freq1[ch-'a']++;
        }
        int l=0;
        for(int r=0;r<s2.length();r++){
            char c=s2.charAt(r);
            freq2[c-'a']++;

            if(r-l+1>s1.length()){
                freq2[s2.charAt(l)-'a']--;
                l++;
            }
            if(r-l+1==s1.length()){
                boolean match=true;
                for(int i=0;i<26;i++){
                if(freq1[i]!=freq2[i]){
                    match=false;
                    break;
                }
                }
                if(match){
                    return true;
                }
            }
        }
        return false;
    }
}
