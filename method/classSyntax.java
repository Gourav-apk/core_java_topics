import java.util.Scanner;
public class  classSyntax{
    int age;
    String name;
    int rollno;
    String address;

    public void setage(int age){
    this.age=age;
    }

    public void setname(String name){
     this.name = name;
    }
   
   public void setrollno(int rollno){
     this.rollno = rollno;
    }
   
   public void setaddress(String address){
    this.address = address;
  
    }

   public int getage(){
    return age;
    }

   public String getname(){
    return name;
    }

   
   public int getrollno(){
    return rollno;
  }
  
  public String getaddress(){
   return  address;
  }

 public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 classSyntax obj  = new classSyntax();
 
 
 obj.setage(21);
 obj.setname("Gourav kumar");
 obj.setrollno(101);
 obj.setaddress("Karanpur haridwar uttrakhand");

 System.out.println("Your age: " + obj.getage());
 System.out.println("Your name: " + obj.getname());
 System.out.println("Your roll number: " + obj.getrollno());
 System.out.println("Your address: "  + obj.getaddress());

 }
} 



