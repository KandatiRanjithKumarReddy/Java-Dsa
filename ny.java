public class ny {
    public static void main(String[] args) {
        int arr [][] = {{1,2,3},{4,5,6},{7,8,9}};
        // trnspose
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<i;j++){
                int ranjith = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = ranjith;
            }
        }
        for(int i=0;i<arr.length;i++){
            reversearr(arr[i]);

        }
    

        for(int i=0;i<arr.length;i++){
            System.out.println();
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
        }
    }
        // reverse the transpose matrix:
        private static void reversearr(int[] ar){
            int i = 0;
            int j = ar.length-1;
            while (i<j) {
                int temp = ar[i];
                ar[i] = ar[j];
                ar[j] = temp;
                i++;
                j--; 
            }
        }       
}
