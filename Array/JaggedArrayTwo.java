import java.util.Scanner;
public class JaggedArrayTwo{
public static void main(String [] args){
  Scanner sc = new Scanner(System.in);
  String  [] [] Name = new String [3][];
 for(int i=0;i<Name.length;i++)
   Name[i] =new String[5];
 
  System.out.println("Memory allocation success");

  for(int i=0;i<3;i++){
    for(int j=0;j<Name.length;j++){
     System.out.println("Please enter the name");
     Name[i][j] = sc.nextLine();
    }
  }
 

  for(int i=0;i<3;i++){
    for(int j=0;j<5;j++){
      System.out.print(Name[i][j] + "\t");
      
     }
   System.out.println("\n");
   }
 }
}