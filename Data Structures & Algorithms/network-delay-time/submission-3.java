class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>()); // nodes start at 1
        for (int[] t : times) adj.get(t[0]).add(new int[] {t[1], t[2]}); // {neighbour, weight}

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[] {k, 0}); // {node, distance}

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int cur = top[0], d = top[1];
            if (d > dist[cur])
                continue; // stale entry, skip
            for (int[] edge : adj.get(cur)) {
                int nxt = edge[0], w = edge[1];
                if (d + w < dist[nxt]) { // found a shorter route
                    dist[nxt] = d + w;
                    pq.add(new int[] {nxt, dist[nxt]});
                }
            }
        }

        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;
            max = Math.max(max, dist[i]);
        }
        return max;
    }
}

// //1 -> [2, 1] [4, 4]
// 2 -> [3, 1]
// 3 -> [4, 1]
// 4 ->