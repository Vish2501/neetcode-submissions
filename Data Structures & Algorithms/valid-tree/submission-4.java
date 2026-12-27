class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        System.out.println(adj);

        Queue<Integer> q = new ArrayDeque<>();
        q.add(0);
        Set<Integer> visited = new HashSet<>();
        while (!q.isEmpty()) {
            int cur = q.poll();
            visited.add(nxt);
            for (int nxt : adj.get(cur)) {
                if (visited.contains(nxt)) {
                   return false;
                }
                else{
                    
                    q.add(nxt);
                
                }
            }
        }
        return true;
    }
}
