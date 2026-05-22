public class palindrome {
    public static void main(String[] args) {
        String str = "abcba";

        isPalindrome(str);

        // String r = "dsa in java ";
        // String t = "";
        // for(int i = r.length()-1;i>=0;i--){
        //     t = t + r.charAt(i);
        // }
        // System.out.println(t+" ");

        // if (t.equals(r)){
        //     System.out.println("palindrome man");
        // }
        // else{
        //     System.out.println("not a palindroem.");
        // }  
    }    
        //method 2:-
        public static void isPalindrome(String str){
            str = str.toLowerCase();
            for(int i=0;i<str.length() / 2;i++){
                char start = str.charAt(i);
                char end = str.charAt(str.length() -1 -i);
                if(start != end){
                    System.out.println(str);
                    System.out.println("no! not apalindrome");
                }
            }
            System.out.println(str);   
            System.out.println("yes! it is a palindrome");
        }
}