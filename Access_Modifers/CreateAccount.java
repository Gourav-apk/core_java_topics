import java.util.Scanner;

class CreateAccount{
 private int Age;
 private String Name;
 private String Address;
 
 public CreateAccount(int Age, String Name , String Address){
 this.Age= Age;
 this.Name = Name;
 this.Address = Address;
 }

 public void show(){
 System.out.println("Age: " + Age);
 System.out.println("Name: " + Name);
 System.out.println("Address: " + Address);
 }

 public static void main(String [] args){
  CreateAccount obj = new CreateAccount(21 , "Gourav kumar" ,  "Karanpur Haridwar uttrakhand");
  obj.show();
 }
}
 