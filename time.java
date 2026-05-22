public class time {
    public static void main(String[] args) {
        int n=8;
        for (int i=n-1;i>=0;i--) {
            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print the first half of the stars
            for (int j = 0; j <= (2*i+1); j++) {
                if(j==0  || i == n-1 || j== 2*i){
                    System.out.print("*");

                }
                else{
                    System.out.print(" ");
                }
                
            }
            // Move to the next line
            System.out.println();
            
        }
        for (int i=1;i<n;i++) {
            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print the first half of the stars
            for (int j = 0; j <= (2*i+1); j++) {
                if(j==0  || i == n-1 || j== 2*i){ // logic for booka komnda
                    System.out.print("*");

                }
                else{
                    System.out.print(" ");
                }
                
            }
            // Move to the next line
            System.out.println();
            
        }
    }
    
}
