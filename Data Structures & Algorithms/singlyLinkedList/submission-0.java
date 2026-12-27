class Node{
    private int val;
    private Node next;
    public Node(int val, Node next) {
        this(val,null);
    }
     public Node(int val, Node next) {
        this.val = val;
        this.next = next;
    }
    

}
class LinkedList {
    private Node head;
    private Node tail;

    public LinkedList(Node head, Node tail) {
        this.head = new Node(-1);
        this.tail = this.head;
    }

    public int get(int index) {
        Node curr = head.next;
        int count = 0;
        while(curr != null){
            if(count == index){
                return curr.val;
            }
            curr = curr.next;
            count++;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newHead = new Node(val);
        newHead.next = head.next;
        head.next = newHead;
        if (newNode.next == null) {  // If list was empty before insertion
            tail = newNode;
        }
    }

    public void insertTail(int val) {

    }

    public boolean remove(int index) {
        
    }

    public ArrayList<Integer> getValues() {

    }
}
