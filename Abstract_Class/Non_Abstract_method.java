abstract class  A{
    void show(){
     System.out.println("Hi i am show method in class name is Non abstract method");
    }
}

class B extends A{
  }

 class Non_Abstract_method{
   public static void main(String [] args){
    B obj = new B();
   obj.show();
  }
}