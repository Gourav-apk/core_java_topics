class stud{
 String name;
 int age;
  stud(String name , int age){
   this.name = name;
   this.age =age;
  }

 public void showdetails(stud s){
  System.out.println("Your name: " + s.name);
  System.out.println("Your age: " + s.age);
 }

 public void show(){
  System.out.println("show method is call");
   showdetails(this);
   System.out.println("show method is destroy");
 }

}

public class student{
  public static void main(String [] args){
  stud sc = new stud("Gorav kumar" , 21);
  sc.show();
 }
}

