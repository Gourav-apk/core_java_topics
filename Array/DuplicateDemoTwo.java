import java.util.Scanner;
public class DuplicateDemoTwo{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
String copyFrom [] =new String [3];
for(int i=0;i<3;i++){
    System.out.println("Please enter the name");
     copyFrom [i] = sc.nextLine();
   }
 String copyTo [] = new String [2];
 System.arraycopy(copyFrom, 0 ,copyTo ,0,1);
 System.out.println(copyTo);
}
}