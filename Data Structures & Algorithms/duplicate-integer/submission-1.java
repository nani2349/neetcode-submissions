class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int nm:nums){
            if(!set.add(nm)){
                return true;
            }

        }
        return false;
     
    }
}
