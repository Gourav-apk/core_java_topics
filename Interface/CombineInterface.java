interface A{
   void show();
}

interface B extends A{
  void output();
 }

class C{
  void me(){
   System.out.println("Hi my name is me method i am from C class");
  }
}

class CombineInterface  extends C implements A{
   public void show(){
    System.out.println("My name is show method i am from interface");
   }

   public void output(){
    System.out.println("My name is output method i am froma interface");
   }

   public static void main(String [] args){
   CombineInterface obj = new CombineInterface();
   obj.me();
   obj.show();
   obj.output();
  }
}
   

