public class ben10 {
    public static void main(String[] args) {
        int n = 5;
        // for reverse:
        // replace 1 st line of for loop :-(int i=n-1;i>=0;--) 
        
        for (int i=n-1;i>=0;i--) {
            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print the first half of the stars
            for (int j = 1; j <= (2*i+1); j++) {
                System.out.print("*");
            }
            // Move to the next line
            System.out.println();
        }
        

        // for konda :
        
        for (int i=1;i<n;i++) {
            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print the first half of the stars
            for (int j = 1; j <= (2*i+1); j++) {
                System.out.print("*");
            }
            // Move to the next line
            System.out.println();
            
        }
    }  
}
