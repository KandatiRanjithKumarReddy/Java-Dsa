import java.util.Arrays;
public class sdsl {
    public static void main(String[] args) {
        int [] arr = {1,1,3,3,6,4,7,9,1,6,3,};
        Arrays.sort(arr);

        // find the unique elements in the java
        
        int [] uniquearray = new int[arr.length];
        int index=0;
        for(int i =0;i<arr.length;i++){
            if(i == 0 || arr[i] !=arr[i-1] ){
                uniquearray[index++] = arr[i];
            }
        }
        for(int i=0;i < uniquearray.length;i++){
            System.out.print(uniquearray[i]+" ");
        }

        
        System.out.println();
        int secondlargest = index > 1 ? uniquearray[index - 2]: -1;
        System.out.println("second largest:"+secondlargest);
    }
}