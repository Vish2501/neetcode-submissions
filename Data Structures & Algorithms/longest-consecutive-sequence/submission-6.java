class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>(List.of(nums));
        int lcs = 0;
        for(int n: nums){
            int i = n;
            int cs = 0;
            while(seen.contains(i)){
                cs++;
                i++;

            }
            lcs = Math.max(lcs,cs);
        }

        return lcs;
        
    }
}
