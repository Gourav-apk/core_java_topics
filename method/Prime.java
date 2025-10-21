import java.util.Scanner;
public class Prime{
 public int prime(int a){
   int count =0;
    for(int i=2;i<a;i++){
       if(a%i==0){
          count++;
          break;
        }
      }
   return count;
  }
public static void main(String [] args){
   Prime obj = new Prime();
   Scanner sc  = new Scanner(System.in);
   int  n;
   System.out.println("Enter the integer number for prime check");
    n= sc.nextInt();
   int p =obj.prime(n);
      if(p==0)
      System.out.println("Given number is a Prime number");
   else
      System.out.println("Given number is a not prime number");
   }
}
  
  
 

 
          