import java.util.Scanner;
public class ThisDemo{
     private int id;
     pivate String name;
     private double marks;
     
     ThisDemo(int id , String name, double marks){
     id = id ;
     name = name;
     marks = marks;
     }

    public static void main(String [] args){
    ThisDemo obj = new ThisDemo(1001 , "Gourav Kumar" , 495.0);
    System.out.println("Name is: " + obj.name);
    }
}
