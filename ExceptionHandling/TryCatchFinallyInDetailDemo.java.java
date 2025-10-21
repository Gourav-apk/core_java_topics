class TryCatchFinallyInDetailDemo{
     public static void main(String [] args){

     try{
         int a,b;
         a=Integer.parseInt(args[0]);
         b=Interger.parseInt(args[1]);

         if( (a>b) || (b<a))
              throw new ArithmeticException();
         if((a==0)||(b==0))
              throw new Exception();

         System.out.println("Thank you for using");
       }
     catch(ArithmeticException e){
            System.out.println("Please enter two values");
       }
     catch(Excepiton ae){
         System.out.println(ae);
     }
    catch(ArrayIndexOutOfBoundException aiob){ 
      System.out.println("Enter the two value");
    }
  }
}
    