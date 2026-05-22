public class arrayliner {
    public static void main(String[] args) {
        int [] arr = {7,5,6,9,3,7,0,9,1};
        int num = 6;
        int arrserach = search(arr, num);
        System.out.println("the given number found at the index:"+arrserach);
        
    }
    public static int search(int [] arr,int num){
        for(int i=0;i<arr.length;i++){
            if(arr[i] == num){
                return i;
            }
        }
        return -1;
    }
    
}
