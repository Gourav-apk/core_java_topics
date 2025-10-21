public class ThisDemo{
  public static void main(String [] args){
    Demo obj = new Demo(1000);
    Demo obj1 = new Demo(3000);
    Demo maxd;
    maxd =obj.greater(obj1);
    maxd.Print();
    
   }
}

class Demo{
  int i;
   
  Demo(int i){
   this.i=i;
   }

  Demo greater(Demo d){
   if(d.i>this.i)
      return d;
   else
      return this;
  }

  public void Print(){
  System.out.println(i);
  }
}