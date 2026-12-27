class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap();

        for(int i = 0; i<nums.length; i++){
            int dif = target - nums[i];
            if(hm.containsKey(dif)){
                int[]result = {hm.get(dif),i};
                return result;
            }
            else{
                hm.put(i, nums[i]);
            }
        }
        int[]none = {};

        return none;

    }

}
