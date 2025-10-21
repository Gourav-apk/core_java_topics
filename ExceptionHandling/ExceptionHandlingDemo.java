import java.util.Scanner;
public class ExceptionHandlingDemo{
   public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
     int i=10 , b=0;
     try{
          b  = Integer.parseInt(args[0]);
           
          int ans  =i/b;
          System.out.println("The ans is: " + ans);
       }
     catch(Exception e){
       System.out.println("Exception is generated: " + e);
      }
   
     String name;
     System.out.println("Enter your name");
     name = sc.nextLine();
     System.out.println("Your name is: " + name);
    
     
   }
}