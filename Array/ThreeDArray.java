import java.util.Scanner;
public class ThreeDArray{
   public static void main(String [] args){ 

  Scanner sc = new Scanner(System.in);
   String Name[][][] =new String [2][3][4];
   for(int i=0;i<2;i++){
       for(int j=0;j<3;j++){
        for(int k=0;k<4;k++){
          System.out.println("Enter the name");
          Name[i][j][k] = sc.nextLine();
        }
     }
   }
  System.out.println("User input is success");
  
    for(int i=0;i<2;i++){
       for(int j=0;j<3;j++){
        for(int k=0;k<4;k++){
          System.out.print("Given name is: " +    Name[i][j][k]);
       }
     System.out.println();
     }
   System.out.println();
   }
 }
}