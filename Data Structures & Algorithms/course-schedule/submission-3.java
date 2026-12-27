class Solution {
    private Map<Integer, List<Integer>> pm;
    private Set<Integer> visited;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
          for(int i=0; i< numCousres; i++){
            pm.put(i, new ArrayList<>());
        }
         for(int i=0; i< prerequisites.length(); i++){
            pm.get(prerequisites[0]).add(prerequisites[1]);
        }
        
        System.out.println(pm);
        return false;
        
    }
}
