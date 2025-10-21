
import java.util.Scanner;
public class ArrayDemo{
  public static void main(String [] args){
  Scanner sc = new Scanner(System.in);
    //
    int age[];
    age = new int[5];
    age[0] =76;
    age[1]=55;
    age[2] =76;
    age[3]=55;
    age[4] =76;
    //age[5]=55;  // error index out of bound exception
  

   for(int i=0;i<age.length;i++){
    System.out.println("The are elements is: "   + age[i]);
  }
  //
  String Name [] = new String [5];
  for(int i=0;i<Name.length ;i++){
    System.out.println("Enter the element");
    Name[i] = sc.nextLine();
   }
  
    for(int i=0;i<Name.length ;i++){
      System.out.println(Name[i]);
      }

  }
}
 
 