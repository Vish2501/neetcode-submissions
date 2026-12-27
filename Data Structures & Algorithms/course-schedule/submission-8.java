class Solution {
    private Map<Integer, List<Integer>> pm = new HashMap<>();
    private Set<Integer> visited = new HashSet<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
          for(int i=0; i< numCourses; i++){
            pm.put(i, new ArrayList<>());
        }
         for(int i=0; i< prerequisites.length; i++){
            pm.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }
        
        for(int c=0; c< numCourses; c++){
            if(!dfs(c)){
                return false;
            }
        }
        return true;
        
    }

    public boolean dfs(int c){
        if(pm.get(c).isEmpty()){
            return true;
        }
        if(visited.contains(c)){
            return false;
        }

        visited.add(c);
        for(int i: pm.get(c)){
            if(!dfs(i)){
                return false;
            }
        }
        visited.remove(c);
        pm.put(c. new ArrayList<>());

        return true;
    }
}
