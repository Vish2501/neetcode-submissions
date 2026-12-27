class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();


        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[0]).add(edges[1]);
            adj.get(edges[1]).add(edges[0]);
        }

        System.out.println(adj);
    }
}
