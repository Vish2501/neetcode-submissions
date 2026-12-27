class Node{
    int key;
    int val;
    Node prev;
    Node next;
    public Node(int key, int val){
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}


class LRUCache {
     Map<Integer, Node> node_map;
     Node head = new Node(0,0);
     Node tail = new Node(0,0);
     int intial_cap;

    public LRUCache(int capacity) {
        node_map = new HashMap<>(capacity);
        intial_cap = capacity;
        head.next = tail;
        tail.prev = head;
        
    }   
    
    public int get(int key) {
        Node cur = node_map.get(key);
        if(cur == null) {
            return -1;
        }
        remove(cur);
        add(cur);
        return cur.val;
    }
    
    public void put(int key, int value) {
        Node existing = node_map.get(key);
        if(existing != null){
           
            existing.val = value;
             remove(existing);
             add(existing);
             return;
        }
        Node new_node = new Node(key,value);
        node_map.put(key, new_node);
        add(new_node);
        if(node_map.size() > intial_cap ){
            Node lru = tail.prev;
            remove(lru);
            node_map.remove(lru.key);
        }

    }

    public void add(Node node){
        Node left = tail.prev;
        Node right = tail;
        left.next = node;
        node.prev = left;
        right.prev = node;
        node.next = right;
    }

       public void remove(Node node){
       Node right = node.next;
       Node left = node.prev;
       left.next = right;
       right.prev = left;
    }
}
