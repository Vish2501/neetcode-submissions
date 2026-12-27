class Solution {
    public String longestPalindrome(String s) {
        String res = "";
        int lenRes = 0;

        for (int i = 0; i < s.length(); i++) {
            int l = i;
            int r = i;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (lenRes < res.length()) {
                    res = s.substring(l, r + 1);
                    lenRes = res.length();
                }

                l--;
                r++;
            }

            int l = i;
            int r = i+1;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (lenRes < res.length()) {
                    res = s.substring(l, r + 1);
                    lenRes = res.length();
                }

                l--;
                r++;
            }
        }
            return res;
    }

}
