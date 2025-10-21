import java.util.Scanner;
public class ConstructorDemo{
       private int roll;
       private String Name;
       private String Address;
  
      public ConstructorDemo(int roll , String Name , String Address){
      this.roll= roll;
      this.Name=Name;
      this.Address = Address;
      }
 
      public String toString(){
        return "Name: " + Name  + " Address: " + Address + "Roll No: " + roll;
      }

   
     public void main(String [] a){
     ConstructorDemo obj = new ConstructorDemo(1001,  "Gourav Kumar" ,  "Karanpur Haridwar Uttrakhand");
     System.out.printlnI(obj);
     }
}
      
        