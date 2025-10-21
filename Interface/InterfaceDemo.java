interface A{
   public void show();
 }

abstract class B implements A{
   public void show(){
     System.out.println("My name is interface");
    }
  abstract void same();
}

class InterfaceDemo  extends B{
  void same(){
   System.out.println("My name is Abstract class");
   }

  public static void main(String [] args){
  InterfaceDemo obj = new InterfaceDemo();
  obj.show();
  obj.same();
   }
}
  