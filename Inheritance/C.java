class A{
   public void one(){
   System.out.println("Hi.. i am A class");
  }
}

class B extends A{
   public void two(){  
   one();
   System.out.println("Hi.. i am B class");
  }
}


class C extends B{
   public static void main(String [] args){
    C obj = new C();
   obj.two();
   System.out.println("Hi.. i am C class");
  }
}