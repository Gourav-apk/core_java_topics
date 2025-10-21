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
        return "Name -> " + Name  + " Address-> " + Address + "Roll No-> " + roll;
      }

   
     public static void main(String [] a){
     Scanner sc = new Scanner(System.in);
     int roll;
     String name;
     String address;
     System.out.println("Enter the your roll no");
     roll = sc.nextInt();
     System.out.println("Enter the your name");
     name = sc.next();
     System.out.println("Enter the your address");
     address = sc.nextLine();
     ConstructorDemo obj = new ConstructorDemo(roll,name, address);
     System.out.println(obj);
     }
}
      
        