class superDemo{
    public void show(int a){
    System.out.println("I am Base class " + a);
    }
    public void maan(){
    System.out.println("I am second method");
    }
    public static void main(String [] args){
    Derrived obj  = new Derrived();
    obj.show2();
   }
}

class Derrived extends superDemo{
   public void show2(){
   super.show(45);
   super.maan();
   System.out.println("I am Derrived class");
   }
}