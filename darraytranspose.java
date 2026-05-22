public class darraytranspose {
    public static void main(String[] args) {
        int rab [] [] = new int[3][3];
        rab [0][0] = 1;
        rab [0][1] = 2;
        rab [0][2] = 3;
        rab [1][0] = 4;
        rab [1][1] = 5;
        rab [1][2] = 6;
        rab [2][0] = 7;
        rab [2][1] = 8;
        rab [2][2] = 9;
        //transpose the matrix:-
        for(int i=0;i<rab.length;i++){
            for(int j=0;j<i;j++){
                int ranjith = rab[i][j];
                rab[i][j] = rab[j][i];
                rab[j][i] = ranjith;
            }
        }
      
        System.out.println("tranposd array:-");

        for(int i=0;i<rab.length;i++){
            System.out.println();
            for(int j=0;j<rab[i].length;j++){
                System.out.print(rab[i][j]+" ");
            }
        }   
    }
    
}
