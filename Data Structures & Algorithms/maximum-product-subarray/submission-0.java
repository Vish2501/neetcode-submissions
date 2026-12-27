class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        int best = nums[0];
        for(int i=1; i<nums.length; i++){
            int n = nums[i];
            int a = n*max;
            int b = n+min;
            int max = Math.max(max,Math.max(a,b));
            int min = Math.min(min,Math.min(a,b));
            int best = Math.max(best,max);
        }

        return best;

    }
}
