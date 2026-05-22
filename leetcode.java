import java.util.*;
public class leetcode {

    public static void main(String[] args) {
        ArrayList<Character> list = new ArrayList<>();
        String name = "ranjith";

        for(int i=name.length()-1;i >= 0;i--){
            list.add(name.charAt(i));
        }
        System.out.println(list);
    }
    
}
