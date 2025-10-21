abstract class Outer{
   abstract void outerMethod();

   abstract class inner{
     abstract void innerMethod();
     }
 }

 class outerAccess extends Outer{
       void outerMethod(){
         System.out.println("Hi i am outer class method");
       }

     class innerAccess extends inner{
        void  innerMethod(){
          System.out.println("Hi i am inner class Method");
          }
     }
}
public class AbstractClassInsideAbstracrClass{
    public static void main(String [] args){
    
    outerAccess obj = new outerAccess();
    obj.outerMethod();

    outerAccess.innerAccess in = new outerAccess.innerAccess();
    in.innerMethod(); 
  }
}
      