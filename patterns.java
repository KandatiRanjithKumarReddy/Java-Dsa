public class patterns {
    public static void main(String[] args) {
        // int n = 5;
        // for(int i=0;i < n;i++){
        //     for(int j=0;j<n;j++){
        //         System.out.print("*"+" ");
        //         if(j != n-1){
        //             System.out.print("-");
        //         }

        //     }
        //     System.out.println();
        // }
        // int n = 3;
        // int c = 20;
        // for(int i=0;i<n;i++){
        //     for(int j =0;j<c;j++){
        //         if(i==0 || i==n-1 || j==0 ||j==c-1){
        //             System.out.print("*");

        //         }
        //         else{
        //         System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
        int n = 5;
        for(int i=0;i  < n;i++){
            for(int j =0; j < n-i; j++){
                System.out.print(" ");
            }
            for(int k =0;k<3;k++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
  