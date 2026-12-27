class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < nums.length+1; i++) {
            buckets.add(new ArrayList<>());
            }

            // key = num, value = freq
            Map<Integer, Integer> freq = new HashMap<>();


            for(int i = 0; i< nums.length; i++){
                freq.put(nums[i], freq.getOrDefault(nums[i], 0)+1);
            }
            System.out.println(freq);

            for(Map.Entry<Integer,Integer> e: freq.entrySet()){
                int num = e.getKey();
                int kr = e.getValue();
                buckets.get(kr).add(num);
            }
            System.out.println(buckets);

            List<Integer> res  = new ArrayList<>();

            for(int i = buckets.size()-1; i>= 0; i--){
                if(buckets.get(i) != null){
                    while(res.size()!= k){
                         for(int j = buckets.get(i).size()-1; j>= 0; j--)
                        res.add(buckets.get(i).get(j));
                    }
                }
            }


        int [] arr = res.stream().mapToInt(Integer::intValue).toArray();
        

        return arr;
        
    }
}
