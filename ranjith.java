public class ranjith {
    public static void main(String[] args) {
        int [] arr = {1,2,3,1,4};
        int n = arr.length;
        int temp =0;
        int l =0;
        int answer = 0;
        int threshold = 8;
        int count = 0;
        for(int r=0;r<n;r++){
            temp = temp+arr[r];
            if(r-l == 3){
                temp = temp - arr[l];
                l++;
            }
            if(r-l+1 == 3){
                answer = temp;
                if(answer >= threshold){
                    count = count+1;
                }
            }
        }
        System.out.println(count);
    }
}