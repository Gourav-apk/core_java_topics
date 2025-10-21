 class Rectangle implements Cloneable{
  int width;
  int length;

  Rectangle(int length, int width){
    this.length = length;
    this.width  = width;
  } 

  public String toString(){
  return  "Width: " + width + " Length: " + length; 
  }

  public static void main(String [] args){
  Rectangle r1 = new Rectangle(33 , 44);

  try{
      Rectangle r2 = (Rectangle)r1.clone();

      System.out.println(r1);
      System.out.println(r2);
      r2.length =90;
      System.out.println("After modifying R2.length");
     System.out.println(r1);
     System.out.println(r2);

   }
 catch(CloneNotSupportedException ce){
  System.out.println(ce);
 }
  
  }
 }