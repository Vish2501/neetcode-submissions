class Solution {
    public int maxProduct(int[] nums) {
        int cmax = nums[0];
        int cmin = nums[0];
        int best = nums[0];
        for(int i=1; i<nums.length; i++){
            int n = nums[i];
            int a = n*cmax;
            int b = n*cmin;
            cmax = Math.max(n,Math.max(a,b));
            cmin = Math.min(n,Math.min(a,b));
            best = Math.max(best,cmax);
        }

        return best;

    }
}
