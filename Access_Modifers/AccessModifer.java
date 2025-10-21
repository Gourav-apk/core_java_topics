 class Visibility{
   public void show(){
     System.out.println("Hi i  am show method ");
  }
}

class AccessModifer{
  static  int a=10;
  Visibility obj = new Visibility();
  public static void main(String [] args){
   
     obj.show();
      System.out.println(a);
  }

 
}