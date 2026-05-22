import java.util.Arrays;
public class ana {
    public static boolean anagrams(String s1,String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        char[] ranjith = s1.toCharArray();
        char[] ranjit = s2.toCharArray();
        Arrays.sort(ranjith);
        Arrays.sort(ranjit); 

        return Arrays.equals(ranjith,ranjit);
    }
    public static void main(String[] args) {
        String s1 = "ranjit";
        String s2 = "ra";
        if(anagrams(s1, s2)){
            System.out.println("yes");
        }
        else{
            System.out.println("no!");
        }
       
    }

}
