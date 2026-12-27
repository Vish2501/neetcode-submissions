class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new TreeSet<>(nums);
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
