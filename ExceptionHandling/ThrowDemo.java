import java.util.Scanner;
public class ThrowDemo{
   public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
     int age;
     System.out.println("Enter your age");
     age  = sc.nextInt();
     if(age<18)
       throw new ArithmeticException("Your are not adult");
      System.out.println("Your age is" + age);
   }
}
        
      