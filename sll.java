public class sll {
    private Node head;
    private Node tail;
    private int size;

    public sll() {
        this.size = 0;
    }
    public void insertfirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
        size++;
    }
    public void insertlast(int val){
        if(tail == null){
            insertfirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
    }
    public void display(){
        Node temp_var = head;
        while(temp_var != null){

            System.out.print(temp_var.value+" -> ");
            temp_var = temp_var.next;

        }
        System.out.println("null");
    }
    public void insertatposition(int val,int index){
        if(index == 0){
            insertfirst(val);
            return;
        }
        if(index == size){
            insertlast(val);
            return;
        }
        Node temp = head;
        for(int i =1;i<index;i++){
            temp = temp.next;
        }
        Node node = new Node(val,temp.next);
        temp.next = node;
        size++;

    }
    public int deletefirst(){
        int val = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return val;
        

       
    }
    public int deletelast(){
        if(size <=1){
            deletefirst();
        }
        Node secondlargest = get(size - 1);
        int val = tail.value;
        tail =  secondlargest;
        tail.next = null;
        size--;
        return val;
        
    }
    public int deleteposition(int index){
        if(index == 0){
            deletefirst();
        }
        if(index == size -1){
            return deletelast();
            
        }
        Node prev = get(index - 1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        return val;

    }
    public Node get(int index){
        Node node = head;
        for(int i=0;i<index;i++){
            node = node.next;
        }
        return node;
    }
    private class Node {
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }
        public Node(int value,Node next){
            this.value = value;
            this.next = next;
        }
    }
    public static void main(String[] args) {
        sll list = new sll();
        list.insertfirst(6);
        list.insertfirst(4);
        list.insertfirst(3);
        list.insertfirst(2);
        list.insertfirst(1);
        list.insertlast(7);
        list.insertatposition(5, 4);
        list.deletefirst();
        list.deletelast();
        list.deleteposition(2);
        list.display();
    }  
} 
