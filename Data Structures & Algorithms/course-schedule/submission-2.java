class Solution {
    private Map<Integer, List<Integer>> pm;
    private Set<Integer> visited;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int i=0; i< numCousres; i++){
            pm.put(i, prerequisites[1]);
        }
        System.out.println(pm);
        return false;
        
    }
}
