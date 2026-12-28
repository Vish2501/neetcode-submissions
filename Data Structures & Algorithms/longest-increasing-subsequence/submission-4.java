class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[nums.length+1][nums.length+1];

        for(int i=n-1; i>=0; i--){
            for(int j = i-1; j>=-1; j--){
            int max = dp[i+1][j+1];
            if(j ==-1|| nums[j]<nums[i]){
                max = Math.max(max, 1+dp[i+1][i+1]);
            }
            dp[i][j+1] = max;
            }
        }
        return dp[0][0];
    }
}
