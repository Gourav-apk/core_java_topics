import java.util.Scanner;
public class StaticDemo{
     public static int a;
     public static void main(String [] args){
     StaticDemo obj = new StaticDemo();
     StaticDemo obj1 = new StaticDemo();
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the value");
     a= sc.nextInt();
     System.out.println("Static variable: " + a);
     System.out.println("Obj throuw access: ");
     obj.a = sc.nextInt();
     System.out.println("Obj throuw access: " + obj.a);
     System.out.println("Obj1 throuw access: ");
     obj1.a =sc.nextInt();
     System.out.println("Obj1 throuw access: " + obj1.a);
   }
}