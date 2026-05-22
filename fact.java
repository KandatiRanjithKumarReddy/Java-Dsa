public class fact {
    public static void main(String[] args) {
        for(int i = 0;i<=10;i++){
            System.out.println("factorial "+i+" : "+number(i));
        }
    }
    public static int  number(int n){
        if( n <= 2){
            return n;
        }
        else{
            return n*number(n-1); // logic.
        }

    }
    
}
