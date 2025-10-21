public class DuplicatDemoArray{
  public static void main(String [] args){
  int [] copyFrom = {10 ,20 ,30 ,40 ,50,60,70,80,90,100};
  int [] copyTo = new int [4];
  System.arraycopy(copyFrom , 4 , copyTo , 0 , 3);
  System.out.println(copyTo);
 }
}