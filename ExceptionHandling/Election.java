import java.util.Scanner;
class AgeException extends Exception{
      public AgeException(String na){
       System.out.println(na);
      }
        
    public String toString(){
     return " You are not adult ";
    }
}

class Election{

   public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter your age check for you are adult and not adult");
  try{
       int age = sc.nextInt();
     if(age>=18){
        System.out.println("You are adult");
      }
     else{
         throw new AgeException("You are not adult");
      }
    }
 catch(Exception e){
       System.out.println(e);
     }

   System.out.println("maint method terminated successfully");
   sc.nextLine();

   String name;
   System.out.println("Enter your name");
   name =sc.nextLine();
   
   System.out.println("Your name is " + name);

  }
}
     
         