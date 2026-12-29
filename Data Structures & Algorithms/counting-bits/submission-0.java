class Solution {
    public int[] countBits(int n) {
        int [] dp = new int[n+1];
        int os = 1;

        for(int i=1; i<=n; i++){
            if(os * 2 == i){
                os = i;

            }
            dp[i] = 1+ dp[i-os];
        }
        return dp;
    }
}
