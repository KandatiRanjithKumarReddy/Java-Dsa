public class problem1 {
    public static void main(String[] args) {
        String s  = "hello";
        int answer = 0;
        
        for(int i=0;i<s.length()-1;i++){
            int a =i;
            int b=i+1;
            int fisrt = s.charAt(a);
            int second = s.charAt(b);
            // coverting char - int.
            int assci = fisrt;
            int bassci = second;
            int temp_var =Math.abs(assci-bassci);
            answer = answer+temp_var;
        }
        System.out.println(answer);

    }
}