class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        dfs(cur, nums, target, 0);

        return res;
    }

    public void  dfs( List<Integer> cur, int [] nums, int target, int i){

            if(target== 0){
                res.add(new ArrayList(cur));
                return;
            }
            if(target <0 || i >= nums.length){
                return;
            }
            cur.add(nums[i]);
            dfs(cur, nums, target-nums[i], i);
            cur.remove(cur.size()-1);
            dfs(cur, nums, target, i+1);



    }
}
