public class MethodStack{
 public void First(){
  System.out.println("I am coming last but going first");
 }
 
 public void second(){
    First();
   System.out.println("I am coming before First but going second");
 }

 public void third(){
   second();
  System.out.println("I am coming before second but going third");
 }
 
 public static void main(String []args){
  MethodStack obj  = new MethodStack();
  obj.third();
  System.out.println(" I am coming first but going last");
 }
}
