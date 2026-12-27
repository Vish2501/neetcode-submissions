class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
        int l = i+1;
        int r = nums.length-1;

        while(l<r){
            int sum = nums[i] + nums[j] + nums[k];
            if(sum == 0){
                List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                result.add(triplet);
            }
            else if(sum < 0){
                r--;
            }
            else{
                l++;
            }

        }
        }

            return result;
    }

}
