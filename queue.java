import java.util.LinkedList;
import java.util.Queue;
public class queue {
    public static void main(String[] args) {
        Queue <String> ranjith = new LinkedList<>();
        ranjith.add("python");
        ranjith.add("java");
        ranjith.add("dsa");
        ranjith.add("html");
        

        System.out.println(ranjith.remove());
        System.out.println(ranjith.remove());
        
        System.out.println(ranjith.remove());   
    }
}
