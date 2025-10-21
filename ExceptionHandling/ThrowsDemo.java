import java.io.*;
class ThrowsDemo{  
   public void show(int a) throws IOException{
    if(a<55)
       throw new IOException("Please enter the valid value");
     System.out.println("valid value "  + a);
    } 
     
   
  public static void main(String [] args){
    ThrowsDemo  obj = new ThrowsDemo();
    
   try{
    obj.show(44);
   
   }
 catch(Exception e){
     System.out.println("Exception is generated: " + e);
    }
    
     System.out.println("Main method is terminated");
   }
}