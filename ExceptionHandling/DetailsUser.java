import java.util.Scanner;
public class DetailsUser{
   public static void main(String [] args){
   Scanner sc  = new Scanner(System.in);
   int age[] = new int[3] ;
   int Age =0;
   String name[] = new String[3] ;
   String Name ="null";
   outer:
        for(int i=0;i<1;i++){
             for(int j=0;j<3;j++){
               System.out.println("Enter your name");
               sc.nextLine();
               name[j] =sc.nextLine();
               System.out.println("Enter your age");
               age[j] = sc.nextInt();
            
              if(name[j] !=Name){
                  System.out.println("Name is available");
                   if(age[j]==Age){
                      System.out.println("Age is available");
                      }
                   else{
                        break;
                       }    
                 }
              else{
                  break;
                }
            }  
        }

     for(int a : age){
       System.out.println(a);
       }
     for(String na : name){
       System.out.println(na);
       }
    }
} 
               

               
    
 
   