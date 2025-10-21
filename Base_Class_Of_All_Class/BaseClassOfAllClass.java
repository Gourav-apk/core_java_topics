class BaseClassOfAllClass{
 int i , w;
 public void set(int  i, int w){
  this.i = i;
  this.w=w;
 }
 
  public void get(){
  System.out.println("Length: "  + i);
  System.out.println("Width: "  + w);
  }


  public static void main(String [] asrgs){
  BaseClassOfAllClass obj = new BaseClassOfAllClass();
  obj.set(33,33);
  System.out.println(obj);
 // System.out.println(obj.toString());
  }
}