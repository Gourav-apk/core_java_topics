public class GetCauseMethodDemo{
    public static void main(String [] args){
     try{

           m1();
           
       }
    catch(Exception e){
 
        System.out.println("Cause: " + e.getCause());
       }
   } 

    public static void m1() throws Exception{
        int arr[] ={10,20,30,40,50};
         try{
              arr[0] =20;
              if(arr[0]<10)
                    arr[0] =40;
              if(arr[0] ==20)
                   System.out.println(10/0);
             }
         catch(ArrayIndexOutOfBoundsException we){
             Exception e = new Exception();
             e.initCause(we);
             throw(e);
          }
         catch(ArithmeticException ae){
            Exception e= new Exception();
            e.initCause(ae);
            throw(e);
          }
    }
}