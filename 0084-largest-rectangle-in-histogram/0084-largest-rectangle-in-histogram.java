class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack <Integer> s = new Stack<>();
        int maxarea= 0 ;
        int n = heights.length;
        for(int i = 0 ;i<=n;i++){
            int curr = (i==n)?0:heights[i];
            while(!s.isEmpty() && heights[s.peek()] > curr){
                int height = heights[s.pop()];
                int width = s.isEmpty()?i:i-s.peek()-1;
                maxarea = Math.max(maxarea,height*width);
            }
            if(i<n){
                s.push(i);
            }

        }
        return maxarea;
    }
}