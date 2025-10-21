import java.util.Scanner;
public class conditionalOperator{
   public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
   int a ,b , max;
   System.out.println("Enter the value" );
   a =sc.nextInt();
   System.out.println(" Enter the value");
   b = sc.nextInt();
   max = (a>b)? a:b;
   System.out.println(max);
 }
}