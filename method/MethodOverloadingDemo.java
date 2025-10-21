 
public class MethodOverloadingDemo{

public static void main(String [] args){
 
 Print(34 );
 }

 public static void Print(int a){
  System.out.println("Given is: " + a);
 }

 public static void Print(int a, int b){
  System.out.println("Given is: " + a);
   System.out.println("Given is: " + b);
 }

 public static void Print(float f){
  System.out.println("Given is: " + f);
 }

}

