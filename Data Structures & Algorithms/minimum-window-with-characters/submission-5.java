class Solution {
    public String minWindow(String s, String t) {  
        HashMap<Character,Integer> map1=new HashMap<>();
        for(char c:t.toCharArray()){
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        HashMap<Character,Integer> map2=new HashMap<>();
        int left=0;
        int count=t.length();
        int start=0;
    
        int min=Integer.MAX_VALUE;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            map2.put(ch,map2.getOrDefault(ch,0)+1);

            if(map1.containsKey(ch)&&map2.get(ch)<=map1.get(ch)){
                count--;
            }
            while(count==0){
                if(right-left+1<min){
                    min=right-left+1;
                    start=left;
                   
                }
                 char ch2=s.charAt(left);
                map2.put(ch2,map2.get(ch2)-1);
                if(map1.containsKey(ch2)&&map2.get(ch2)<map1.get(ch2)){
                 count++;
            }
            left++;
           
            }
            
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(start,start+min);
        
        
    }
}
