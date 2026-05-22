import java.util.ArrayList;
import java.util.List;
public class customqueue<T> {
    private List<T> queue;

    public customqueue() {
        queue = new ArrayList<>();
    }

    public void enqueue(T element){
        queue.add(element);
    }
    public T dequeue(){
        if(isEmpty()){
            System.out.println("the queue is empty");
            return null;
            
        }
        return queue.remove(0);
        
    }
    public boolean isEmpty(){
        return queue.isEmpty();
    }
    public int size(){
        return queue.size();
    }

    public T peek(){
        if(isEmpty()){
            System.out.println("the queue is empty");
            return null;
        }
        return queue.get(0);
    }
    public void printqueue(){
        System.out.println("the elements of the queue is:");
        for(T element : queue){
            System.out.println(element+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        customqueue<Integer> queue = new customqueue<>();
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(4);
        queue.enqueue(6);
        queue.enqueue(9);
        queue.printqueue();
        System.out.println("dequeued:="+queue.dequeue());
    }
}
