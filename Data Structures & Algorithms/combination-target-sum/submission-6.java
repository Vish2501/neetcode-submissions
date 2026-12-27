class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();    
        List<Integer> cur = new ArrayList<>();
        dfs(0, cur, nums, target );
        return res;
    }


    public void dfs(int i, List<Integer> cur, int[]nums, int target ){
        if(target == 0){
             res.add(new ArrayList<>(cur));
            return;
        }
        if (target < 0 || i >= nums.length) {
            return;
        }
        cur.add(nums[i]);
        dfs(i, cur, nums, target-nums[i]);
        cur.remove(cur.size()-1);
        dfs(i+1, cur, nums, target);


    }
}
