public class ConstructorOverloading{
   
  ConstructorOverloading(){
      System.out.println(" i am default constructor");
   }
   ConstructorOverloading(int a){
      System.out.println(" i am paramrterize  constructor " + a);
   }
   ConstructorOverloading(int a , int b){
      System.out.println(" i am constructor " + a);
      System.out.println(" i am constructor " + b);
   }
  
  public static void main(String []args){
   ConstructorOverloading obj = new ConstructorOverloading();
  }
}