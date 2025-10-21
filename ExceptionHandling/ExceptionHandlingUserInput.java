import java.util.Scanner;
public class ExceptionHandlingUserInput{
   public String name;
   public int age;
   public float marks;
   public int rollNo;
  
  public ExceptionHandlingUserInput(){ }

  public void setValue(){
   Scanner sc = new Scanner(System.in);
    System.out.println("Enter your name" );
    name =sc.nextLine();
    System.out.println("Enter your age");
     try{
         age = sc.nextInt();
       }
      catch(Exception e){
        System.out.println(".........Wrong input  please enter integer value........");
      }
 
      System.out.println("Enter your marks");
      try{
        marks =sc.nextFloat();
        }
      catch(Exception e){
       System.out.println("..........Wrong input please enter float value.......");
       }
      
       System.out.println("Enter your roll number");
        try{
          rollNo =sc.nextInt();
         }
       catch(Exception e){
            System.out.println("......Wrong input please enter integer value.....");
         }
      }

   public void getValue(){
     System.out.println("Your name is: " + name);
     System.out.println("Your age is: " + age);
     System.out.println("Your marks is: "  + marks);
     System.out.println("Your roll number is: " + rollNo);
    }

   public static void  main(String [] args){
    ExceptionHandlingUserInput obj = new ExceptionHandlingUserInput();
    obj.setValue();
    obj.getValue();
   }
}
              