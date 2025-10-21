import MyArray.*;

class A implements CustomeArray{
    public void output(){
       System.out.println("Hi my name is Custome array");
     }

    public static void main(String []agrs){
     
     A obj = new A();
     obj.output();
    }
}