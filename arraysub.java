public class arraysub {
    
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4};
        System.out.println("sub arrays:-");
        for(int si = 0; si < arr.length; si++) {
            for(int ei = si; ei < arr.length; ei++) {
                for(int k = si; k <= ei; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }
}
