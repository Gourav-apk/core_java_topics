import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ClassDetails{
    public static void main(String [] args){
    Myvillege my = new Myvillege();
    Class c1 =my.getName();
   
    System.out.println(c1.getName());
  
  }
}

 class Myvillege{
   private String Name;
   private String Address;
    

  public void setName(){}
  public void getName(){}
  public void setAddress(){}
  public void getAddress(){}
  
}