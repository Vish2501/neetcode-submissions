class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
         Map<Integer, Integer> ge = new HashMap<>();
          int [] res = new int [nums1.length];
            Arrays.fill(res, -1);
        for(int i=0; i<nums1.length; i++){
                ge.put(nums1[i],i);

            }
        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0; i<nums2.length;i++){
            int curr = nums2[i];
            while(!st.isEmpty() && curr > st.peek()){
                int x = st.pop();
                res[ge.get(x)] = curr;
            }
            if(ge.containsKey(curr)){
                st.push(curr);
            }
        }
           
            return res;
    }
}