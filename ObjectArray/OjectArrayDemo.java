import java.util.Scanner;
public class OjectArrayDemo{
public String name;
public String Address;
public int age;
public String Email;

public static void main(String []args){
Scanner sc = new Scanner(System.in);
OjectArrayDemo index[] = new OjectArrayDemo[5];

for(int i=0;i<5;i++){
  index[i]= new OjectArrayDemo();
}

System.out.println("Object array create successfully"); 
 
for(int i=0;i<5;i++){
   System.out.println("Enter the your name");
   index[i].name = sc.nextLine();
   System.out.println("Enter the your age");
   index[i].age = sc.nextInt();
   System.out.println("Enter the your address");
   index[i].Address = sc.nextLine();
   index[i].Address = sc.nextLine();
   System.out.println("Enter the your email");
   index[i].Email = sc.nextLine();
  }
  
  int n;
  System.out.println("Enter the index for show detail");
  n = sc.nextInt();
 for(int i=0;i<1;i++){
   System.out.println(index[n].name);
   System.out.println(index[n].age);
   System.out.println(index[n].Address);
   System.out.println(index[n].Email);
  }
 }
}