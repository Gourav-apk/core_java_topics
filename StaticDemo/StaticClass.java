public  class StaticClass{
    static class show{
        public void printf(){
        System.out.println("My name is printf");
       }
    }

  public static void main(String []args){
  StaticClass obj = new StaticClass();
   show.obj.printf();
 }
}