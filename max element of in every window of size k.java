import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        
        int [] arr = new int[len];
        
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        
        
        int n = arr.length;
        int k=3;
        int l=0;
        int [] ans = new int [n-k+1];
        // int temp=0;
        int x=0;
        
        for(int r=0;r<n;r++){
            
            if(r-l==k){
                l++;
            }
            
            if(r-l+1 == k){
                ans[x++]= big(arr,l,r);
            }
        }
        
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
        sc.close();
    }
    public static int big(int [] arr,int l,int r){
        int max=Integer.MIN_VALUE;
        for(int i=l;i<=r;i++){
            if(arr[i] > max){
                max=arr[i];
            }
            
        }
        return max;
    }
}