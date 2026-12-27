class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            int l = i + 1;
            int r = nums.length - 1;
            int sums = nums[i] + nums[l] + nums[r];
            List<List<Integer>> res = new ArrayList<>();
            while (l < r) {
                if (sums > 0) {
                    r--;
                } else if (sums < 0) {
                    l++;
                } else {
                    res.add(new ArrayList<>(List.of(nums[i], nums[l], nums[r])));
                }
            }
        }

        return res;
    }
}
