public class  arraynumberooccurrences {
    public static void main(String[] args) {
        int arr [] = {7,5,6,9,3,7,7,0,8,0};
        int count = 0;
        for(int i =0;i<arr.length;i++){
            if(arr[i] == 0){
                count = count + 1;
            }
        }
        System.out.println(count);
    }
}
