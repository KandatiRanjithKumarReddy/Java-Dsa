public class cll {
    private Node head;
    private Node tail;
    private int size;

    public cll(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insert(int val){
        Node node = new Node();
        node.val = val;
        if(head == null){
            head = node;
            tail = node;
            node.next = head;
        }
        else{
            tail.next = node;
            node.next = head;
            tail = node;
        }
        size++;
    }
    public void display(){
        Node temp = head;
        do{
            System.out.print(+temp.val+" -> ");
            temp = temp.next;
        } while(temp != head);
        System.out.println("TAiL");

    }
    public void delete(int val) {
        if (head == null) {
            return; // List is empty
        }
    
        if (head == tail) {
            // Only one node in the list
            if (head.val == val) {
                head = null;
                tail = null;
            }
            return;
        }
    
        // Check if the head node needs to be deleted
        if (head.val == val) {
            head = head.next;
            tail.next = head;
            return;
        }
    
        // Traverse the circular list to find and delete the node
        Node temp = head;
        while (temp.next != head) {
            if (temp.next.val == val) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }
    
    private class Node {
        int val;
        Node next;
    }
    public static void main(String[] args) {
        cll list = new cll();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        list.insert(5);
        list.insert(6);
        list.delete(4);
        list.display();
        System.out.println(list.size);

    }
}
