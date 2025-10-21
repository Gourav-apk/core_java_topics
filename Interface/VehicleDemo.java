import java.util.Scanner;

class Vehicle{
   int noSeats;
   int speed;
   String fuel;
   
   public Vehicle(int noSeats , int speed , String fuel){
    this.noSeats = noSeats;
    this.speed = speed;
    this.fuel =fuel;
   }

   public String toString(){
    return "No of Seats: " + noSeats + " Speed: " + speed + " Fuel:" + fuel;
   }
   
}

interface FlyingObject{
   int maxheigth =20200;
 }

class Aeroplane extends Vehicle implements FlyingObject{
  int takeOfSpeed;
  
  public Aeroplane(int noSeats , int Speed , String fuel , int takeOfSpeed){
   super(noSeats , Speed , fuel);
   this.takeOfSpeed = takeOfSpeed;
  }

  public String toString(){
  String aeroPrint;
  
  aeroPrint = "Attribute of Aeroplane\n";
  aeroPrint = aeroPrint + " No of Seats " + noSeats + " Fuel used " + fuel ;
  aeroPrint = aeroPrint + " Maximum Heigth: " + maxheigth;
  aeroPrint = aeroPrint + " Take of speed " + takeOfSpeed;
  return aeroPrint;

  }
}


class Rocket  extends Vehicle implements FlyingObject{
    public Rocket (int noSeats , int speed, String fuel){
      super(noSeats , speed, fuel);
     }
}

class Bus extends Vehicle{
   String type;
   
   public Bus(int noSeats , int speed , String fuel , String type){
   super(noSeats , speed , fuel);
   this.type = type;
   }

   public String toString(){
    String aeroPrint;
    aeroPrint  = "Attributes of Bus\n";
    aeroPrint = aeroPrint + " No of seats " + noSeats  + " Fuel used " + fuel;
       
    aeroPrint = aeroPrint + " Type " + type;
    return aeroPrint;
   }
}

class VehicleDemo{
    public static void main(String [] args){
    
    Vehicle v[] = new Vehicle[5];
    Scanner sc = new Scanner (System.in);
    for(int i = 0; i<5 ; i++){
      System.out.println("Enter 1 to and 2 and 3");
      int choice = sc.nextInt();
      if(choice ==1){
         int seats, speed;
         String fuel, type;
      
         System.out.println("Enter seats , speed , fuel , type");
         seats = sc.nextInt();
         speed = sc.nextInt();
         fuel = sc.nextLine();
         fuel = sc.nextLine();
         type = sc.nextLine();
         type = sc.nextLine();
         v[i] = new Bus(seats, speed, fuel , type);
          System.out.println(v[i]);
        }
      else if(choice ==2){
       
          int seats , speed  , takeofspeed;
          String fuel;
          System.out.println("Enter seats , takeofspeed, speed , fuel");
          seats =sc.nextInt();
          speed =sc.nextInt();
          takeofspeed = sc.nextInt();
          fuel =sc.nextLine();
          fuel =sc.nextLine();
         v[i] = new Aeroplane(seats, speed, fuel , takeofspeed);
         System.out.println(v[i]);
       }
      else{
        int seats ;
        String fuel;
        int speed;
        System.out.println("Enter seats, fuel , speed");
        
        seats =sc.nextInt();
        fuel =sc.next();
        speed = sc.nextInt();
        v[i] = new Rocket(seats , speed , fuel);
       }

       int count =0;
        for(i=0; i<5;i++){
            if(v[i] instanceof FlyingObject)
               count++;
               System.out.println(v[i]);
         }
      System.out.println("Total flying object are: " + count);    
    } 
  }
}
     

