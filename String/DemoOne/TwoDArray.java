public class TwoDArray {

    int [][][]arr = new int [2][3][4];
     public static void main(String [] args){
        TwoDArray obj = new  TwoDArray();
         for(int i=0;i<2;i++){
            for(int j =0;j<3;j++){
                for(int k =0;k<4;k++){
                    obj.arr[i][j][k] =i*j*k;
                }
            }
         }

         for(int i=0;i<2;i++){
            for(int j =0;j<3;j++){
                 for(int k =0;k<4;k++){
                         System.out.print(obj.arr[i][j][k] + "\t");
                 }
             System.out.println("\n");
            }
            System.out.println("\n");
         }
     }

    
}
