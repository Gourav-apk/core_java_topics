import Join.JoinClass;
import java.util.Scanner;

public class AccessClass{
    public static void main(String[]agg){
     Scanner sc = new Scanner(System.in);
     JoinClass obj = new JoinClass();
     String name ;
     System.out.println("Enter your name");
     name = sc.nextLine();
     int age ;
      System.out.println("Enter your age");
      age = sc.nextInt();

     obj.input(name ,age);
     }
}