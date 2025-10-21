import java.util.Scanner;
class FinallyBlock{
   public void Ages(int age[]){
      for(int a : age){
        System.out.println("Given age is:" + a);
      }
    }
  
 public static void main(String []args){
       FinallyBlock obj = new FinallyBlock();
       Scanner sc = new  Scanner(System.in);
       
       int age[] = new int[5];
        
          for(int i=0;i<age.length;i++){
           System.out.println("Enter your age: ");
                 try{
             age[i] =sc.nextInt();
            }
           catch(Exception e){ 
             System.out.println("Please enter interger value only" + e);
             sc.nextLine();
             
            }
           finally{
                   System.out.println("Thank for giving value");
            }
            
        }
       
        
         obj.Ages(age);
    }
}