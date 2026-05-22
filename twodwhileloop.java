public class twodwhileloop{
    public static void main(String[] args) {
        int [][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        // int r = arr.length;
        // int c = arr[0].length;
        // int i = 0;
        // int j =0;
        // while(i<r && j<c){
        //     System.out.println(arr[i][j]);
        //     i++;
        //     j++;
        // }
        
        //reverse diagonal:
        int r = arr.length;
        int c = arr[0].length;
        int i = 0;
        int j =c-1;
        while(i<r && j>=0){
            System.out.println(arr[i][j]);
            i++;
            j--;
        }
        // print from row index[1]:
        // int r = arr.length;
        // int c = arr[0].length;
        // int i = 1;
        // int j = 0;
        // boolean istrue = true;
        // while(i<r && j<c){
        //     System.out.println(arr[i][j]);
        //     if(arr[i][j] != 1){
        //         istrue = false;
        //     }
        //     i++;
        //     j++;
        // }
        // System.out.println(istrue);   
    }
}