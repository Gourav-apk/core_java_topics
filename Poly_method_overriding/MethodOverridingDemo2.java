import java.util.Scanner;
class MethodOverridingDemo2{
  public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter 1 to create Batman and 2 to create Bowler");
   int choice = sc.nextInt();
   sc.close();
   
  if(choice ==1){
     Batman b = new Batman("India" ,"Rohit" , 4,5);
    }
   else{
   Bowler d = new Bowler("India" , "Irfan" , 4,3);
  }
  b.Print();
 }
}

class Cricketer{
  String countryName;
  String playerName;
  
  public Cricketer(String countryName  , String playerName){
  this.countryName = countryName;
  this.playerName = playerName;
  }

 public void Print(){
   System.out.println("Country name: " + countryName);
   System.out.println("Player name: " + playerName);
 }
}


class Batman extends Cricketer{
  int no50s;
  int no100s;

  public Batman(String countryName , String playerName ,int no50s , int no100s){
   super(countryName , playerName);
   this.no50s =no50s;
   this.no100s = no100s;
  }

  public void Print(){
   super.Print();
   System.out.println("No of 50s: " + no50s);
   System.out.println("No of 100s: " + no100s);
  }
}  

class Bowler extends Cricketer{
  int wicket;
  int GivenRun;

  public Bowler(String countryName , String playerName ,int wicket , int GivenRun){
   super(countryName , playerName);
   this.wicket = wicket;
   this.GivenRun =GivenRun;
  }

  public void Print(){

   super.Print();
   System.out.println("wicket: " + wicket);
   System.out.println("Given run: " + GivenRun);
  }
} 



