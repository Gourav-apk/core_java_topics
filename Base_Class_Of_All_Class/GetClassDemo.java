class GetClassDemo{
  int maan ;
  String father;
  public static void main(String [] args){
  GetClassDemo obj = new GetClassDemo();
  String name = obj.getClass().getField(obj).getName();
  System.out.println(name);
 }
}