public class arraynumbermisssing {
    public static void main(String[] args) {
        int [] arr = {1,3,4,5};
        int n = 5;
        System.out.println("missing number is: "+missing(arr, n));
    }
    public static int missing(int [] arr,int n){
        int expectedsum = n * (n + 1) / 2;
        int actualsum =0;
        for(int i=0;i <arr.length;i++){
            actualsum += arr[i];
            
        }
        return expectedsum - actualsum;
    }
}
