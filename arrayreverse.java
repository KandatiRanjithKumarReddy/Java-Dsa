import java.util.Scanner;
public class arrayreverse{
    public static void main(String[] args) {
        System.out.println("the no.of array elements:-");
        Scanner r = new Scanner(System.in);
        int n = r.nextInt();
        int arr [] = new int[n];

        System.out.print("original arrray:-");
        for(int i=0;i<arr.length;i++){
            arr[i] = r.nextInt();
        }
        int i=0;
        int j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        System.out.print("reversed array :-");
        for(int k =0;k<arr.length;k++){
            System.out.print(+arr[k]+" ");
        }
        r.close();
    }
}