public class InitailizerBlock{
    static {
       System.out.println("Hi.. my name is static block");
     }
    
   {
      System.out.println("Hi..my name is initailezer block");
   }
  
  InitailizerBlock(){
    System.out.println("Hi..my name is default constructor");
   }

  public static void main(String [] args){
    InitailizerBlock obj =new InitailizerBlock();
    InitailizerBlock obj2 = new InitailizerBlock();
    }
}