class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int max=0;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<=n;i++){
            int h = (i==n)? 0:heights[i];
            while(!stack.isEmpty() && h< heights[stack.peek()]){
                int height=heights[stack.pop()];
                int width= stack.isEmpty()?i:i-stack.peek()-1;
                int area=height*width;
                max=Math.max(max,area);
            }
            stack.push(i);
        }
        return max;
        
    }
}
