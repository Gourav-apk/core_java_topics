import java.util.Scanner;
class  Holder{
   private int account;
   private int pin;
   private String name;
  
   public void setAccount(int account){
     this.account = account;
   }
  
   public void setPin(int pin){
    this.pin= pin;
   }
    
    public void setname(String name){
    this.name =name;
   }

   public void getAccount(){
   System.out.println("Your account no is: " + account);
   }
 
   public void getpin(){
    System.out.println("Your pin no is: " + pin);
   }
  
   public void getName(){
    System.out.println("Your are name is: " + name);
   }

}

class Single extends Holder{
   public static void main(String [] name){
   Single obj = new Single();
   Scanner sc = new Scanner(System.in);
   int a;
   int pin;
   String  Name;
   System.out.println("Enter your account no");
   a =sc.nextInt();
   obj.setAccount(a);

   System.out.println("Enter your pin");
   pin = sc.nextInt();
   obj.setPin(pin);
   
   System.out.println("Enter your name");
   Name = sc.nextLine();
   Name =sc.nextLine();
   obj.setname(Name);
   System.out.println("Check your details");
   System.out.println("..........1.Account " + "2.Pin" + "3.name" + "4. All...........");

   for(int i=0;i<5;i++){
      int choice ;
      System.out.println("Enter your choice");
     choice=sc.nextInt();

      switch(choice){
      case 1 : obj.getAccount();
      break;
      case 2 : obj.getpin();
      break;
      case 3 : obj.getName();
      break;
      case 4: 
             obj.getAccount();
             obj.getpin();
             obj.getName();
        
      break;
     }

   }

  System.out.println("main method is end");
}
}
          
   
  
   
 
   