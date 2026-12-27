class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int[] time : times) {
            adj.computeIfAbsent(time[0], key -> new ArrayList<>()).add(new int[]{time[1], time[2]});
        }
        PriorityQueue<int []> mh = new PriorityQueue<>();
        Set<Integer> visited = new HashSet<>();
        mh.add(new int []{0,k});
       

        while(!mh.isEmpty()){
            int [] node = mh.poll();
            int d = node[0];
            int n = node[1];
            for(int [] edge: adj.get(n)){

            }
        }
        return -1;
    }
}
