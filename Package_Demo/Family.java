import sulendra.sulendraFamily;
import Kala.KalaFamily;

class Family{
   public static void main(String [] args){
     System.out.println("....Package one.....");
     sulendraFamily obj = new sulendraFamily();
     obj.BigBrother();
     System.out.println("....Package two.....");

     KalaFamily obj1 = new KalaFamily();
     obj1.smallBrother();
    
  }
}