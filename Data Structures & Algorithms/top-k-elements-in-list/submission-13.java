class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq_map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            freq_map.put(nums[i], freq_map.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> entry : freq_map.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();
            buckets[count].add(num);
        }

        List<Integer> res = new ArrayList<>();
        for (int i = buckets.length - 1; i > 0 && res.size() < k; i--) {
            if (!buckets[i].isEmpty()) {
                for (int x = 0; x < buckets[i].size(); x++) {
                    if (res.size() == k) {
                        break;
                    }
                    res.add(buckets[i].get(x));
                }
            }
        }

        int[] result = new int[k];
        for (int j = 0; j < k; j++) {
            result[j] = res.get(j);
        }
        return result;
    }
}