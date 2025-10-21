 
public class Duplicate{
  public static void main(String [] args){
  char[] copyFrom ={'a' ,'b' ,'c', 'd' , 'e' ,'f' ,'f' ,'g'};
  char [] copyTo = new char[3];
  System.arraycopy(copyFrom , 3 , copyTo , 0,2);
  System.out.println(copyTo);
   
  }
}