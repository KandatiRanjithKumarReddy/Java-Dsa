public class recursion {


    
    public static void recursive(int n){
        // base condition
        if(n == 11){
            return;
        }

        // body
        System.out.print(n+" ");
        
        // recursive call :
        recursive(n+1);
    }
    public static void main(String[] args) {
        fibseries(10);
        
    }
    public static int  fib(int n){
        if(n ==0 || n == 1){
            return n;
        }
        return fib(n-1)+fib(n-2); // logoc
    }
    // to print the fib series .....
    public static void fibseries(int a){
        for(int i=0;i<a;i++){  
            System.out.println("index"+" "+i+" "+":"+" "+fib(i)); 

        }
    }


}
