class Base{
 public static void main(String [] args){
 Ajay obj = new Ajay();
  obj.maan();
 }
}

class Gourav{
  public void show(Gourav k){
  System.out.println("Thank you");
  k.maan();
  }
}

class Ajay extends Gourav{
  public void maan(){
     super.show(this);
  }
}
   
