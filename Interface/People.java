interface A{
   int age =21;
   String name ="Gourav kumar";
 }

interface B{
  float heigth =168.3f;
  float width = 24.1f;
 }
 
interface C{
  int weigth = 50;
  String color="Grey White";
  void show();
}

class People implements A , B , C{
     public void show(){
      System.out.println(" .......... People details.............");
     }
     public static void main(String [] args){
     People obj = new People();
     obj.show();
     System.out.println("Age: " + age);
     System.out.println("Name: " + name);
     System.out.println("Heigth: " + heigth);
     System.out.println("Width: " + width);
     System.out.println("Weigth: " + weigth);
     System.out.println("Color: " + color);
  }
}