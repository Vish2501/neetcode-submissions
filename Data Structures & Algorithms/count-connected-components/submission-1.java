class Solution {

    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        Set<Integer> visit = new HashSet<>();

         for(int i=0; i<n; i++) adj.add(new ArrayList<>());

        for(int i=0; i<edges.length; i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        System.out.println(adj);
        int res = 0;
        for(int i=0; i<n; i++){
            if(!visit.contains(i)){
                bfs(adj, visit, i);
                res++;
            }
        }

        return res;
    }

    public void bfs(List<List<Integer>> adj,  Set<Integer> visit, int node){
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(node);
        visit[node] = true;
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int nxt: adj.get(cur)){
                if(!visit.contains(nxt)){
                visit.add(nxt);
                q.offer(nxt);
                }
            }
        }
    }
}
