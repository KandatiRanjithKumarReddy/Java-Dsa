public class arraymaxmin {
    public static void main(String[] args) {
        int arr [] = {500,2,3,4,5,6,7,100};
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        int min = arr[0];
        for(int j = 0;j< arr.length;j++){
            if(arr[j]<min){
                min = arr[j];
            }
        }
        System.out.println("min element"+" "+min);
        System.out.println("max element:"+" "+max);
        

    } 
}
