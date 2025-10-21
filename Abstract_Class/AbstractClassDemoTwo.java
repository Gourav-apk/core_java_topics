 abstract class  B{
   abstract void show();
   public void non(){
    System.out.println("Hi my name is Non static method");
    }

   final void me(){
    System.out.println("Hi i am final method ");
    }

  static void s(){
    System.out.println("Hi i am static method ");
  }
}

class A extends B{
     void show(){
      System.out.println("Hi i am A class");
      }
 }


class  AbstractClassDemoTwo{
 public static void main(String [] args){
   A a = new A ();
   a.show();
   a.me();
   B.s();
  a.non();
  }
}
  