public class ThrowInExceptionHandling{
    public static void main(String [] args){
    int a ,b;
    try{
         a= Integer.parseInt(args[0]);
         b =Integer.parseInt(args[0]);
       if(b==0)
          throw new ArithmaticException();
         int ans =a/b;
          System.out.println("The answer is: " + ans);
        }
       catch(ArithmaticException e){
           System.out.println("Sorry could not divide by zero ...please");
        }
    }
 }