class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
         Map<Integer, Integer> ge = new HashMap<>();
        for(int i=0; i<nums1.length; i++){
                ge.put(nums1[i],i);

            }
            int [] res = new int [nums1.length];
            Arrays.fill(res, -1);
            for(int i=0; i<nums2.length; i++){
                if(ge.containsKey(nums2[i])){
                    for(int j=i; j<nums2.length; j++){
                        if(nums2[j]> nums2[i]){
                            res[ge.get(nums2[i])] = nums2[j];
                            break;


                        }

                    }
                }
            }

        return res;
    }
}