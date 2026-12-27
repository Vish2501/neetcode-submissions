class LRUCache {
    Node head = new Node(0,0);
    Node tail = new Node(0,0);
    Map<Integer, Node> node_map;
    int cache_capacity;

    public LRUCache(int capacity) {
        node_map = new HashMap<>(capacity);
        this.cache_capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = node_map.get(key);
        if (node == null) {
            return -1;
        }

        remove(node);
        add(node);
        // reorder it here
        return node.val;
    }

    public void put(int key, int value) {
        Node existing = node_map.get(key);
        if (existing != null) {
            existing.val = value;
            remove(existing);
            add(existing);
            return;
           
        }
        Node ne = new Node(key,value);
        node_map.put(key, ne);
        add(ne);

        if (node_map.size() > cache_capacity) {
            // evict
            Node lru = head.next;
            node_map.remove(lru.key);
            remove(lru);
            
        }
    }

    public void remove(Node node) {
        Node left = node.prev;
        Node right = node.next;
        left.next = right;
        right.prev = left;
    }
    public void add(Node node) {
        Node left = tail.prev;
        Node right = tail;
        left.next = node;
        node.prev = left;
        right.prev = node;
        node.next = right;
    }
    class Node {
        int key;
        int val;
        Node prev;
        Node next;
        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            
        }
    }
}
