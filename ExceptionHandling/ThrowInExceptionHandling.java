public class  ThrowInExceptionHandling{
    public static void main(String [] args){
    int a ,b;
    try{
         a= Integer.parseInt(args[0]);
         b =Integer.parseInt(args[1]);
       if(b==0)
          throw new ArithmeticException();
         int ans =a/b;
          System.out.println("The answer is: " + ans);
        }
       catch(ArithmeticException e){
           System.out.println("Sorry could not divide by zero ...please");
        }
    }
 }