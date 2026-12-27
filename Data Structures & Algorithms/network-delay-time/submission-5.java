class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int[] time : times) {
            adj.computeIfAbsent(time[0], key -> new ArrayList<>())
                .add(new int[] {time[1], time[2]});
        }
        PriorityQueue<int[]> mh = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        
        Set<Integer> visited = new HashSet<>();
        mh.offer(new int[] {0, k});
        int t = 0;
        while (!mh.isEmpty()) {
            int[] node = mh.poll();
            int d = node[0];
            int n = node[1];
            if (visited.contains(n1)) {
                continue;
            }
            visited.add(n);
            t = d;
            for (int[] edge : adj.get(n)) {
                int w = edge[1];
                int nxt = edge[0];
                 if (!visited.contains(nxt)) {
                mh.offer(new int[]{w,nxt});
            }
            }
        }
        return visited.size() == n ? t : -1;
    }
}
