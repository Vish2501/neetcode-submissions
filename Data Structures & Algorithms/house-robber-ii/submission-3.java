class Solution {
    public int rob(int[] nums) {
 
       int case1 = robRange(nums, 0, nums.length-1);
        int case2 = robRange(nums, 1, nums.length);

        return Math.max(case1,case2);
    }

    private int robRange(int[] nums, int start, int end) {
    // your exact loop, but i goes from start to end
        if (nums.length == 1) return nums[0];
        int rob1 = 0;
        int rob2 = 0;

        for(int i=start; i<end; i++){
            int temp = Math.max(nums[i]+rob1,rob2);
            rob1 = rob2;
            rob2 = temp;
        }
        return rob2;
}
}
