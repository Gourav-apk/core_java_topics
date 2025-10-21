class Base{
  final int i;
  int age;

  public Base(int i , int age){
   this.i=i;
   this.age = age;
  }

 public void show(){
  System.out.println("Final value: " + i);
  System.out.println("Non final value: " + age);
 }
}

class FinalDemoTwo{
  public static void main(String [] args){
   Base obj = new Base(22,33);
   Base obj2= new Base(44,55);
   obj2.i=90;


   obj.show();
   System.out.println(".................");
   obj2.show();
  }
}