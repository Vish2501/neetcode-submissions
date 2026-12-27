class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] pre = new int[nums.length];
        pre[0] =1;
        for(int i=1; i<pre.length; i++){
            pre[i] = pre[i-1] * nums[i-1];
        }
        int [] suf = new int[nums.length];
        suf[suf.length-1] =1;
        for(int i=suf.length-2; i>=0; i--){
            suf[i] = suf[i+1] * nums[i+1];
        }


        int [] res = new int[nums.length];

        for(int i=0; i<res.length;i++){
            res[i]= suf[i]*pre[i];
        }

        return res;
    }

    // [48,24,6,1]
    // [1,1,2,8]
}  
