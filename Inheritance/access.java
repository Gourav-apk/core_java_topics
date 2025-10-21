import java.util.Scanner; 

interface Login{
   int age[] = new int[10];
   String name[] = new String[10];
   String address[] = new String[10];
    
}

class signup implements Login{
   public static int count;
    {
      count=0;
    }

    public void setValues(int age , String name , String address , int no){
        Scanner sc = new Scanner(System.in);
         while(count<no){
           System.out.println("Enter your name ");
           name[count]=sc.nextLine();
           System.out.println("Enter your age");
           age[count]=sc.nextInt();
           System.out.println("Enter your address");
           address[count] = sc.nextLine();
           Id =count+1;
           count++;
         }
    }
    
    public void getValues(int id){
       System.out.println("Customer name is: " + name[id]);
       System.out.println("Customer age is: " + age[id]);
       System.out.println("Customer address is: " + address[id]);
     }            
    
}

class access{
      public static void main(String [] args){
       signup obje = new signup();
       Scanner sc = new Scanner(System.in);
 
       System.out.println("..........Welcome to Banking system..............");
       int i;
       System.out.println("...1.Enter your id OR 2. Create account......");
       i = sc.nextInt();
       switch(i){
           case 1: 
                 System.out.println("Enter your id:");
                 i =scanting();
                 getValues(i);
           case 2:
                  int a ;
                  String n;
                  String A;
                  System.out.println("Enter your age:");
                  a =sc.nextInt();
                  
                  System.out.println("Enter your name:");
                  n =sc.nextLine();

                 
                  System.out.println("Enter your age:");
                  A=sc.nextLine();

                   obje.setValues(a , n , A ,1);
                      
            }
       
      }
}
