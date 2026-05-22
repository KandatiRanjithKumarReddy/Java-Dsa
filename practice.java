
public class practice{
    public static void main(String[] args) {
        // System.out.println("Enter the no.of elements:-");
        // Scanner scanner = new Scanner(System.in);
        // int n = scanner.nextInt();
        // int[] arr = new int[n];

        // System.out.println("Enter the elements in a array:");
        // for(int i=0;i<arr.length;i++){
        //     arr[i] = scanner.nextInt();
        //     System.out.print(arr[i]+" ");
        // }
        // scanner.close(); 


        // int n = 13;
        // for(int i=1;i<=10;i++){
        //     System.out.println(n+" * "+i+" = "+n*i);

        // }


        int nums[] = {4,8,1,0,4,2,4,3,1,6,8,500};
        // for(int i=0;i<arr.length;i++){
        //     for(int j=i+1;j<arr.length;j++){
        //         if(arr[i] == arr[j]){
        //             System.out.println("Pairs :-(" + i + ", " + j + ")");
                    
        //         }

        //     }
        // }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }
        System.out.println(max);
    }
}