class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[]dp = new boolean[s.length()+1];
        dp[n] = true;
        
        for(int i =n-1; i>=0; i--){
            for(String w: wordDict){
                int len = w.length();
                if(i+len<=n){
                    if( w.equals(s.substring(i, i+len)) && dp[i+len]){
                        dp[i] = true;
                    }
                    
                }
                
              
            }
        }
        return dp[0];
    }
}
