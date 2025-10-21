import java.util.Scanner;
public class CreateAccount{
   public String name;
   public int id;
   public String p_n;
   public String address;
  
  public void setname(String name){
   this.name= name;
  }
 
 public void setid(int id){
  this.id = id;
  }

 public void setphone(String p_n){
  this.p_n = p_n;
 }

 public void setaddress(String address){
  this.address = address;
 }


 public String getname(){
  return name;
 }

 public int getid(){
  return id;
 }

public String getphone(){
 return p_n;
 }

public String getaddress(){
 return address;
 }

 

 public static void main(String [] args){
 Scanner sc  = new Scanner(System.in);
 CreateAccount obj = new CreateAccount();
 String name;
  
 String phone;
 String address;
 
 System.out.println("Enter your name");
 name =sc.nextLine();
 System.out.println("Enter the phone number");
 phone =sc.next();
 System.out.println("Enter your address");
 address = sc.nextLine();

 obj.setname(name);
 obj.setid(101);
 obj.setphone(phone);
 obj.setaddress(address);

 obj.getname();
 obj.getid();
 obj.getphone();
 obj.getaddress();
 
 }
  
}

