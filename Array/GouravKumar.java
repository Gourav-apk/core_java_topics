 import java.util.Scanner;
public class GouravKumar{
  public void pass(String [][] Name){
   System.out.println("\n");
   System.out.println("I am pass method");
   for(int i=0;i<Name.length;i++){
    for(int j =0;j<Name[i].length;j++){
    System.out.print(Name[i][j] + "\n");
    }
    System.out.println("\n");
   }  
  }
 public static void main(String [] args){
 GouravKumar obj = new GouravKumar();
  
 Scanner sc = new Scanner(System.in);
 String [][] Name = new String [3][];
 Name[0] =new String [2]; 
 Name[1] =new String [4];
 Name[2] =new String [6];

 for(int i=0;i<Name.length;i++){
    for(int j =0;j<Name[i].length;j++){
    System.out.println("please enter the name");
    Name[i][j] = sc.nextLine();
   }
  }

 
 for(int i=0;i<Name.length;i++){
    for(int j =0;j<Name[i].length;j++){
    System.out.print(Name[i][j] + "\n");
   }
  System.out.println("\n");
  }
 obj.pass(Name);
 }
}