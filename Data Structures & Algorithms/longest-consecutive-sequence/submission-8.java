class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            seen.add(n);
        }
        int lcs = 0;
        for (int n : seen) {
            if (seen.contains(n - 1))
                continue;

            int i = n;
            while (seen.contains(i)) {
                i++;
            }
            lcs = Math.max(lcs, i - n);
        }

        return lcs;
    }
}
