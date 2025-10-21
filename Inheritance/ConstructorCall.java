class ConstructorCall{
    public static void main(String [] args){
    Derrived obj = new Derrived();
    obj.printj();
   }
}

class Base{
  protected int i;
  public void printI(){
  System.out.println(i);
 }
}

class Derrived extends Base{
    int j;

    public void printj(){
    System.out.println("J : " + j);
   }
}