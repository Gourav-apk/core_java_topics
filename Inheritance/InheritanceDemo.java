import java.util.Scanner;
import java.lang.reflect.*;
class student{
   public int age;
   public String name;
   public String  father;
   public String address;

  public void show(int n){
   for(int i=0;i<n;i++){
     System.out.println(name);
     System.out.println(father);
     System.out.println(address);
     System.out.println(age);
     System.out.println(".............Addmission success..............");
    }
 }
}
class InheritanceDemo extends student{
  public static void main(String [] args){
  InheritanceDemo obj = new InheritanceDemo();
  Class cls =obj;
  System.out.println("class name: " + cls.getName());
  
   
  }
}