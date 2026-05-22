import java.util.*;
public class arraysum {
    public static void main(String[] args) {
        System.out.print("enter the nof elements:");
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int arr [] = new int[n];
        

        System.out.println("elements in an array:-");
        for(int i = 0;i < arr.length;i++){
            arr[i] = sc.nextInt();
        } 
        System.out.println();
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum = sum + arr[i];

        }
        System.out.println("sum="+" "+sum);
        sc.close();
    }
}
