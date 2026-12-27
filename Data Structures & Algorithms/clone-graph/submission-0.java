/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
         public Node cloneGraph(Node node) {
        // null check
        if(node == null){
            return null;
        }
        // create map
        Map<Node,Node> hm = new HashMap<>();
        // return dfs(...)
        return dfs(node, hm);
    }

    private Node dfs(Node node, HashMap<Node, Node> hm) {
        if(hm.containsKey(node)){
            return hm.get(node);
        }
        // already cloned? return it
        // make clone, store in map
        Node clone = new Node(node.val);
        hm.put(node, new Node(node.val));
        for(Node n: clone.neighbours){
            n.neighbors.add(dfs(n, map));
        }
        // for each neighbour: clone.neighbors.add(dfs(neighbour, map))
        // return clone
        return clone;
    }
        
    }
}