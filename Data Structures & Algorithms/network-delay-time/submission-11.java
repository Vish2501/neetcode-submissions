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
            int d1 = node[0];
            int n1 = node[1];
            if (visited.contains(n1)) {
                continue;
            }
            visited.add(n1);
            t = d1;
            if(adj.containsKey(n1)){
            for (int[] edge : adj.get(n1)) {
                int d2 = edge[1];
                int n2 = edge[0];
                 if (!visited.contains(n2)) {
                mh.offer(new int[]{d1+d2,n2});
            }
            }
        }
        }
        return visited.size() == n ? t : -1;
    }
}
