import java.util.Scanner;
public class looping{
  public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
   String [] Name = new String [4];
    for(int i=0;i<4;i++){
       Name[i] = sc.nextLine();
      }
   System.out.println("Enter name succecssfully");

     for(String name :Name){
         System.out.println("Given name is: " + name);
      }
  }
}

    

       
   