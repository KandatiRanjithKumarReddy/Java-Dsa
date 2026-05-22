public class numberchanging {
    public static void main(String[] args) {
        patternprint(6);

        
    }
    public static void patternprint(int n ){
        int count = 1;
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){

                if(i>=j){ // for pyramid structure.
                    System.out.print(count+" ");
                    count++;
                }
            }
            System.out.println();
        }
    }
    
}
// floyd's pattern = number changing pyramid pattern
