public class arrayzero {
    public static void main(String[] args) {
        int arr [] = {7,0,6,0,9,3,7,0,8,0};
        movezerostoanend(arr);
        System.out.println("array after moves to an end:-");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void movezerostoanend(int [] arr){
        int zeroindex = 0;
        for(int i=0;i<arr.length;i++){  // for traversing 
            if(arr[i] != 0){ 
                int temp = arr[zeroindex];
                arr[zeroindex] = arr[i];
                arr[i] = temp;
                zeroindex++;
            }
        }
    } 
}