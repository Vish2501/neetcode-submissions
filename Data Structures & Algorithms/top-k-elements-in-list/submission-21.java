class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < nums.length + 1; i++) {
            buckets.add(new ArrayList<>());
        }

        // key = num, value = freq
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }
        System.out.println(freq);

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int num = e.getKey();
            int kr = e.getValue();
            buckets.get(kr).add(num);
        }
        // System.out.println(buckets);

        int[] res = new int [k];
        int index = 0;
        for (int i = buckets.size() - 1; i >0 && index < k; i--) {
            for (int num : buckets.get(i)) {
                res[index++]= num;
                if (res.length == k)
                    return res;
            }
        }


        return res;
    }
}
