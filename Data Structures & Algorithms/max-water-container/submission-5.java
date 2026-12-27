class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length -1;
        int max_area = 0;
        while(l<r){
            int length = r-l;
            int breadth = Math.min(heights[l],heights[r]);
            System.out.println("length=" + length);
            System.out.println("breadth=" + breadth);
            int area = length * breadth;
            max_area = Math.max(area,max_area);
            if(heights[l]<heights[r]){
                l++;
            }
            else{
                r--;
            }
            
        }

        return max_area;

        
    }
}
