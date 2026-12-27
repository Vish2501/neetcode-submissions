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
        if (newHead.next == null) {  // If list was empty before insertion
            tail = newHead;
        }
    }

    public void insertTail(int val) {
        Node newTail = new Node(val);
        tail.next = newTail;
        tail = tail.next;
    }

    public boolean remove(int index) {
          int i = 0;
        Node curr = this.head;
        while (i < index && curr != null) {
            i++;
            curr = curr.next;
        }
        if (curr != null && curr.next != null) {
            if (curr.next == this.tail) {
                this.tail = curr;
            }
            curr.next = curr.next.next;
            return true;
        }
        return false;


        
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        Node curr = this.head.next;
        while(curr != null){
            res.add(curr.val);
            curr = curr.next;
        }
        return res;
    }
}
