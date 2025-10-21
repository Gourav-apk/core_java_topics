import java.util.Scanner;
  class BreakStatment{
    public static void main(String [] args){
    Scanner sc  = new Scanner(System.in);
    int prime;
    System.out.println("Enter the number for prime:");
    prime = sc.nextInt();
    int count=0;
    int s=0;
    for(int i=2;i<prime;i++){
       if(prime%i==0){
          count++;
          s=i;
          break;
        }
     }  
       if(count ==0)
       System.out.println(prime + " is prime number");
      else
        System.out.println(prime + " is not prime number");

     System.out.println("number is: " + s);
  }
}  