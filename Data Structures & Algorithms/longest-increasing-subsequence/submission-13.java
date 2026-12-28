class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
       int [] dp = new int [n];
       Arrays.fill(dp, 1);
       int max = 0;
       for(int i = n-1; i>=0; i--){
        for(int j = i; j<n; j++){
            if(nums[i] < nums[j]){
                 dp[i] = Math.max(dp[i], dp[j] + 1);
            }
        }
        max = Math.max(max, dp[i]);   // after the inner loop
       }
      
       return max;
    }
}
