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
   }
}
     

