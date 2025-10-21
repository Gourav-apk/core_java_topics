import java.util.ArrayList;
class WrapperDemo5{
  public static void main(String [] args){
  ArrayList<Integer> mynumber = new ArrayList<Integer>();
  mynumber.add(10);
  mynumber.add(100);
 mynumber.add(1000);
 mynumber.add(10000);
 mynumber.add(100000);

for(int ele : mynumber){
  System.out.println(ele);
 }
}
}