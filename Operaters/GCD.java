public class GCD{
  public void finalize(){
   System.out.println("Object is garbage colleded");
  }
  
 public static void main(String [] args){  
   GCD  o1 = new GCD();
   GCD o2 = new GCD();
   o1=null;
   o2 =null;
   System.gc();
   
}

}