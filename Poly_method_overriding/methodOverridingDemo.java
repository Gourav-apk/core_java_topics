class Base{
  protected void Print(){
    System.out.println("Hello From Base");
  }
}

class Derrived extends Base{
   protected void Print(){
     System.out.println("Hello Fromm Derrived");
   }
}

class methodOverridingDemo{
  public static void main(String [] args){
  Base b = new Derrived();
  b.Print();
  
 }
}