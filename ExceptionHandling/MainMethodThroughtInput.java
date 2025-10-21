public class MainMethodThroughtInput{
   public static void main(String  [] args){
    int age;
     try{
        age = Integer.parseInt(args[0]);
        System.out.println("This is the answer " + age);
      }

      
    catch(Exception e){
      System.out.println("Please enter valid value");
     }
    finally{
        System.out.println("Thanks enter the your age");
     }
   
   }
}
       