public class ts {
    public static void main(String[] args) {
        int n = 5;
        for(int i=1;i<=n;i++){
            // for loop 1 : for spaces
            for(int j=1;j<=n-1;j++){
                System.out.print(" ");
            }
            // for loop 2 : for stars
            for(int j =1;j<= (2*i-1);j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    
}
