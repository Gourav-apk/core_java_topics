public class TypeOfException{
     public static void main(String [] args) throws Exception{
      System.out.println("Program is started");
      int a = Integer.parseInt(args[0]);
      int b =Integer.parseInt(args[1]);
      
    if(a<b || a>b){

      System.out.println("Answer is: " + (a/b));
      throw new Exception();
    }

      System.out.println("Program is terminated");
   }
}
       