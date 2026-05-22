public class dll {
    private Node head;
    private int size;
    public dll(){
        this.head = null;
        this.size = 0;

    }
    public void inserfirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.back = null;
        if(head != null){
            head.back = node;

        }
        head = node;
        size++;
    }
    public void insertlast(int val){
        Node node = new Node(val);
        Node temp = head;
        if(head == null){
            head = node;
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
        node.back = temp;
        size++;

    }
    public void insertAtPosition(int pos, int val) {
        if (pos < 0 || pos > size) {
            System.out.println("Position out of bounds");
            return;
        }

        if (pos == 0) {
            inserfirst(val);
            return;
        }

        if (pos == size) {
            insertlast(val);
            return;
        }

        Node node = new Node(val);
        Node temp = head;

        for (int i = 0; i < pos - 1; i++) {
            temp = temp.next;
        }

        node.next = temp.next;
        node.back = temp;
        temp.next = node;
        node.next.back = node;
        
        size++;
    }



    public void display(){
        Node temp = head;
        Node last = null;
        while (temp != null) {
            System.out.print(temp.val+" <-> ");
            last = temp;
            temp = temp.next;
            
        }
        System.out.println("END");
        System.out.println("print reverse:-");

        while(last != null){
            System.out.print(last.val+" <-> ");
            last = last.back;
        }
        System.out.println("START");
    }
    public class Node{
        int val;
        Node next;
        Node back;

        public Node(int val){
            this.val = val;
        }
        
        public Node (int val,Node next,Node back){
            this.val = val;
            this.next = next;
            this.back = back;
        }
      

    }
    public static void main(String[] args) {
        dll list = new dll();
        list.inserfirst(5);
        list.inserfirst(4);
        list.inserfirst(3);
        list.inserfirst(2);
        list.inserfirst(1);
        list.insertlast(6);
        list.insertAtPosition(3, 33);
        list.display();
        
    }
}
