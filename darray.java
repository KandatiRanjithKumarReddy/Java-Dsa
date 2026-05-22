public class darray {
    public static void main(String[] args) {
        int myarray [] [] = {{1,2},{3,4},{5,6}};
        System.out.println("tha array 1:-");
        for(int i=0;i<myarray.length;i++){
            System.out.println();
            for(int j=0;j<myarray[i].length;j++){
                System.out.print(myarray[i][j]+" ");
            }
        }
        System.out.println();
        System.out.println("the array 2:-");
        int myarr [] [] = new int[2][3];
        myarr[0][0] = 1;
        myarr[0][1] = 2;
        myarr[0][2] = 9;
        myarr[1][0] = 3;
        myarr[1][1] = 4;
        myarr[1][2] = 7;
        for(int i=0;i<myarr.length;i++){
            System.out.println();
            for(int j=0;j<myarr[i].length;j++){
                System.out.print(myarr[i][j]+" ");
            }
        }
        // to print the diagonal elements:
        System.out.println();
        System.out.println("diagonal :");
        for(int i=0;i<myarr.length;i++){
            for(int j=0;j<myarr.length;j++){
                if(i == j) {
                    System.out.print(myarr[i][j]+" ");
                }
            }
        }
        System.out.println();
        System.out.println("reverse diagonal:-");
        int [][] arr = {{1,4,3},{9,4,6},{8,5,1}};
        int r = arr.length;
        int c = arr[0].length;
        for(int i=0;i<r;i++){
            int j = c-i-1;
            System.out.println(arr[i][j]);
        }
    }
}
