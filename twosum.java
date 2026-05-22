public class twosum {
    public static void main(String[] args) {
        int n = 5;
        int [] arr = {2,5,3,1,8};
        int target = 78;
        String twosum = ts(n, arr, target);
        System.out.println("sum is:"+twosum);
        
    }
    public static String ts(int n,int[] arr,int target){
        for(int i=0;i<n;i++){
            for(int j = i+1;j<n;j++) {
                if(arr[i]+arr[j] == target) return "yes";
            }
        }
        return "no";
    }
}
