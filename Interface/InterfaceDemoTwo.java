interface  A{
   int b=90;
   void show();
 }

class InterfaceDemoTwo implements A{
  public void show(){
   System.out.println("Hi my name is show method i am from interface");
  }
 public static void main(String [] args){
  InterfaceDemoTwo obj  = new InterfaceDemoTwo();
  obj.show();
  System.out.println(b);
 }
}