final class A{
   abstract void show();
  }

class B extends A{
   void show(){
    System.out.println("Hi aman");
   }
}

class  AbstractAndFinal{
  public static void main(String [] args){
  B ojb = new B();
  }
}