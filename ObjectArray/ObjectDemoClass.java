import java.util.Scanner;
public class ObjectDemoClass{
  public int width =0;  //  instance variable
  public int length=0;  // instance variable

public static void main(String [] args){
  ObjectDemoClass obj[] = new ObjectDemoClass[5];  //  Object Array 
  Scanner sc = new Scanner(System.in);
    for(int i=0;i<5;i++){
        obj[i] = new ObjectDemoClass();   //  memory allocation of every object
     }

   for(int i=0;i<5;i++){
       System.out.println("Enter the Width");
       obj[i].width = sc.nextInt();
        System.out.println("Enter the length");
        obj[i].length = sc.nextInt();
       }
       
      int n;
      System.out.println("Enter the Object Array index");
      n = sc.nextInt();
      for(int i=0;i<1;i++){
       System.out.println(obj[n].width);
       System.out.println(obj[n].length);
      }
    
  System.out.println("Object Array Successfully");
 }
}

  
