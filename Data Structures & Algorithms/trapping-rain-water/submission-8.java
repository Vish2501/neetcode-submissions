class Solution {
    public int trap(int[] height) {
        if(height.length ==0){
            return 0;
        }
        int l = 0;
        int r = height.length-1;
        System.out.println(r);
        int lmax = height[l];
        int rmax = height[r];
        int total = 0;
        while(l<r){
            total += Math.min(lmax,rmax) - height[l];
            if(lmax < rmax){
                l++;
            }
            else{
                r--;
            }
            lmax = Math.max(lmax,height[l]);
            rmax = Math.max(rmax,height[r]);
            
        }
        return total;
    }
}
