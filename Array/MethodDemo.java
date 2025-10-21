 

public  class MethodDemo{

    public int call(int a , int b){
       System.out.println("Hi i am call method");
        return a+b;
      }

  public static void main(String  []args){
  MethodDemo obj = new MethodDemo();
  System.out.println("Main method excute");

     int store = obj.call(33,33);
   System.out.println("Sum is" + store);
   System.out.println("Hi");

   }
}