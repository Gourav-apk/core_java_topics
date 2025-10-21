class ParameterizConstructor{
    public static void main(String [] args){
    C obj  = new C("969078436");
   }
}

class A{
   A(int age ,String name , String phone){
   System.out.println("Age: " + age);
   System.out.println("Name: " + name);
   System.out.println("Phone: " + phone);
   System.out.println("Hi .. i am A class Parameterized constructor");
  }
}

class B extends A{
   public B(String name , String phone){
    super(21 , name , phone);
    System.out.println("Name: " + name);
    System.out.println("Phone: " + phone);
    System.out.println("Hi .. i am B class Paramerterized constructor");
   }
}

class C extends B{
  public C(String phone){
   super("Gourav kumar" ,phone);
   System.out.println("Phone: " + phone);
   System.out.println("Hi .. i am C class Parameterized constructor");
  }
}