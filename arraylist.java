import java.util.*;
public class arraylist {
    public static void main(String [] args){
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        ArrayList<Integer> even = new ArrayList<>();
        even.add(2);
        even.add(8);
        even.add(2);

        arr.add(even);

        ArrayList<Integer> odd = new ArrayList<>();
        odd.add(1);
        odd.add(5);
        odd.add(9);

        arr.add(odd);

        System.out.println(arr);

        // String s = "Ran";
        // ArrayList<String> arr = new ArrayList<>();

        // for(int i =0;i<s.length();i++){
        //     for(int j=i;j<s.length();j++){
        //         String temp =s.substring(i, j+1);
        //         arr.add(temp);
        //     }
        // }
        // System.out.println(arr+" ");
    }
}
