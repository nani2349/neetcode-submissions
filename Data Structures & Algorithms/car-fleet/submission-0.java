class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n=position.length;
        Integer[] order = new Integer[n];
        for(int i=0;i<n;i++){
            order[i]=i;
        }
        Arrays.sort(order,(a,b)-> Integer.compare(position[b],position[a]));
        Stack<Double> s = new Stack<>();
        for(int i=0;i< n;i++){
            int index = order[i];
            double time= (double)(target-position[index])/speed[index];
             
            if(s.isEmpty() || time>s.peek()){
                s.push(time);
            }
        }
        return s.size();

        
    }
}
