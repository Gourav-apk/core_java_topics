import java.util.Scanner;

public class Recursion{
public static int itself(int n){
     if(n==0)
        return 1;
     else
    return n*itself(n-1);
 }
 
 public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 int n;
 System.out.println("Enter the number for Fuctorial");
 n = sc.nextInt();
 int re =itself(n);
 System.out.println("Given number fuctorial is: " + re);
 }
}