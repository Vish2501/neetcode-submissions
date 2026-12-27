class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int dif = target - nums[i];
            if(seen.containsValue(dif)){
                return new int []{seen.getKey(),i};
            }
            seen.put(i,nums[i]);
        }
        return new int [] {};
    }
}
