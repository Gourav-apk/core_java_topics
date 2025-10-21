class outer{
  static class inner{
     void show(){
      System.out.println("Hi .. I am inner class");
      }
     }
   public void  show1(){
     System.out.println("Hi .. I am outer class");
    }    

  public static void main(String [] args){
   outer.inner obj = new outer.inner();
   outer obj1 = new outer();
   
    obj.show();
    obj1.show1();
    }
}