public class array {
    public static void main(String[] args) {
        
        int arr [] = {1,2,3,7,5,6,7};
        System.out.println("the array 1 is :");
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("the array two is:");

        int arr2 [] = new int[5];
        arr2 [0] = 1;
        arr2 [1] = 3;
        arr2 [2] = 4;
        arr2 [3] = 5;
        arr2 [4] = 7;
        for(int j=0;j<arr2.length;j++) {
            System.out.print(arr2[j]+" ");
        }
    }
}
