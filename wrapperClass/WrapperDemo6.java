import java.util.ArrayList;
class WrapperDemo6{
 public static void main(String [] args){
 ArrayList<Integer> age = new ArrayList<Integer>();
 age.add(20);
 age.add(30);
 age.add(45);
 age.add(54);
 age.add(54); 

for(int ele : age){
 System.out.println(ele);
 }
}
}
 