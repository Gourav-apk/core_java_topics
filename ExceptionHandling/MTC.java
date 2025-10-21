class MTC{
     public static void main(String [] args){

     try{
         int a,b;
         a=Integer.parseInt(args[0]);
         b=Integer.parseInt(args[1]);

         if( (a>b) || (b<a))
              throw new ArithmeticException();
         if((a==0)||(b==0))
              throw new Exception();

         System.out.println("Thank you for using");
       }
     catch(ArithmeticException e){
            System.out.println("Please enter two values");
      
       }
      catch(ArrayIndexOutOfBoundsException aiob){ 
      System.exit(aiob);
    }
     catch(Exception ae){
         System.out.println(ae);
     }
     finally{
        } 
  }
}
    