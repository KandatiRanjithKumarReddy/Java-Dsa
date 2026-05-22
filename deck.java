import java.util.*;
public class deck {
    public static void main(String[] args) {
        Deque<Integer> ranjith =  new ArrayDeque<>();
        ranjith.add(1);
        ranjith.add(2);
        ranjith.add(3);
        ranjith.add(4);
        ranjith.add(5);
        System.out.println(ranjith.reversed());
        System.out.println("deleted element:="+ranjith.pop());
        System.out.println(ranjith.reversed());
    }
}
