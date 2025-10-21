abstract class AbstractClass{
   abstract static void show();
   abstract void maan();
   abstract void give();
 }

abstract class A extends AbstractClass{
    void show(){
     System.out.println("Hi i am show method");
    }
}

class B extends A {
  void maan(){
   System.out.println("Hi i am maan method ");
  }
  
 void give(){
    System.out.println("Hi i am give method");
   }
}

public class abstractDemo{
   public static void main(String [] args){
   B obj = new B ();
   A.show();
   obj.maan();
   obj.give();
  }
}
  