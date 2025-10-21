import java.util.Scanner;
public class forEach{
    public static void main(String [] args){
    Scanner sc  = new Scanner(System.in);
    int num;
    System.out.println("How many candidate partysapet in the  Form");
    num = sc.nextInt();
    String name[] = new String[num];
    for(String Name : name){
      System.out.print("Enter Name");
      Name =sc.nextLine();
      System.out.println("Given name is: " + Name);
    }
 }
}   

 
    