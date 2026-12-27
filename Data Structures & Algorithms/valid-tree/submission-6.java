class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        System.out.println(adj);

        Queue<int[]> q = new ArrayDeque<>();      // {node, parent}
        q.add(new int[]{0,-1});
        Set<Integer> visited = new HashSet<>();
        while (!q.isEmpty()) {
            int []cur = q.poll();
            int nd = cur[0];
            int parent = cur[1];
            visited.add(cur);
            for (int nxt : adj.get(nd)) {
                if (nxt == parent) continue;       // the road we came in on

                if (visited.contains(nxt)) {
                   return false;
                }
                else{
                    
                    q.add(new int[]{nxt,nd});
                
                }
            }
        }
        return visited.size()== n;
    }
}
