interface I{
   abstract void am();
   //default void f(){
  //    System.out.println("My name is f method i am from I interface");
   //}
   public static void show(){
     System.out.println("Hi  i am static method in show");
    }
}

class DefautlInInterface implements I{
     public void am(){
           
       }

      public static void main(String [] args){
      DefaultInInterface obj = new DefaultInInterface();
      //obj.f();
      I.show();
     }
}