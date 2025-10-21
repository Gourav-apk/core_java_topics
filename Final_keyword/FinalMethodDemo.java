class Base{
   public final void show(){
     System.out.println("final method in Base class ");
  }
}

class Derrived  extends Base{
   public void show(){
   System.out.println("Final method in Derrived class");
   }
}

public class FinalMethodDemo{
  public static void main(String [] args){
  Derrived obj  = new Derrived();
   obj.show();
  }
}