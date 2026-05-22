public class arraydivisible {
    public static void main(String[] args) {
                int arr [] = {3,3,9,10};
                int count = 0;
                for(int i =0;i<arr.length;i++){
                    int temp = arr[i];
                    if(temp%2==0){
                        count = count + 1;
                    }
                }
                System.out.println(count);
        
    }
    
}
