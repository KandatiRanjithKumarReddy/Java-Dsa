public class arrayoddeven {
    public static void main(String[] args) {
        int ran[] = {7,5,6,9,3,7,7,0,8,0};
        // odd numbers:
        System.out.print("odd ="+" ");
        for(int i =0;i<ran.length;i++){
            if(i%2 != 0){
                System.out.print(i+" ");
            }
        }
        System.out.println();
        //even numbers:
        System.out.print("even ="+" ");
        for(int i =0;i<ran.length;i++){
            if(i%2 == 0){
                System.out.print(i+" ");
            }
        }
    }
    
}
