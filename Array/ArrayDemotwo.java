import java.util.Scanner;

public class ArrayDemotwo{
   public static void main(String [] args){

   Scanner sc  = new Scanner(System.in);
   String Name[][] = new String [2][2];
   for(int i=0;i<2;i++){
      for(int j=0;j<2;j++){
          System.out.println("Enter the name");
         Name[i][j] =sc.nextLine();
      }
    }  
  System.out.println("user input is success");
 
     for(int i=0;i<2;i++){
      for(int j=0;j<2;j++){
        System.out.println("Given name is: " + Name[i][j]);
      }
    }  
  }
}