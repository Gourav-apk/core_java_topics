class A{
   public A(){
    System.out.println("Hi .. i am A class Constructor Default");
   }
}

class B extends A{
  public B(){
   System.out.println("Hi i am B class constructor default");
  }
}
 
class C extends B{
  public C(String a){
   System.out.println("Hi i am C class constructor default: " + a);
  }
}


class DefaultConstructor_inheritance extends C {

   public DefaultConstructor_inheritance (){
   super("Gourav kumar");
    System.out.println("Hi.. i am Default Constructor");
   }

  public static void main(String[] agrs){
    DefaultConstructor_inheritance obj = new  DefaultConstructor_inheritance ();
  
 }
}
   