class Solution {
    public int countSubstrings(String s) {
        int n = s.length() - 1;
        int res = 0;
        boolean[][] dp = new boolean[n][n];
        for (int i = n; i >= 0; i--) {
            for (int j = i; j <n+1; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[i + 1][j + 1])) {
                    dp[i][j] = true;
                    res++;
                }
            }
        }
        return res;
    }
}
