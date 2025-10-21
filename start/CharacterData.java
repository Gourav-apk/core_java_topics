import java.util.Scanner;
 class Pass{
  void show(){ 
    int age ;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your age");
    age = sc.nextInt();
    System.out.println("Your are age : " + age);
   System.out.println(" hi i am Pass class");
  
  }
}

class CharacterData{
   float f = 4.4f;
    
  public static void main(String [] args){
  Pass p = new Pass();
  CharacterData obj =new  CharacterData();
  System.out.println(obj.f);
   p.show();
 }
}