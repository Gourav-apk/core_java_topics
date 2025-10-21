import java.util.Scanner;
class Details{
      String name;
      int id;
   public void user(){
     Scanner sc = new Scanner(System.in);
      
     try{
         System.out.println("Enter your name");
         name = sc.nextLine();
         System.out.println("Enter your id");
         id = sc.nextInt();
        }
      catch(Exception e){
        System.out.println("Exception is generated: " + e);
       }
    }
  
    public void access(){
      System.out.println("Your name is: " + name);
      System.out.println("Your id is: " + id);
     }
 }

public class ExceptionSecondclass{
   public static void main(String [] args){
     Details obj =new Details();
     obj.user();
     obj.access();
   }
}

      
      