import java.io.*;
class  Gourav{
  public void m(int a) throws IOException{
      if(a<10)
         throw new IOException("Please enter the 10 greater value");
      System.out.println("Given value is: " + a);
  }
 
  public void n() throws IOException{
   
      
        m(1);
      
  }

 
  public static void main(String [] args) throws IOException{
     Gourav obj = new Gourav();
     obj.n();
    }
}