import java.util.Scanner;
public class ForEachloop{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int num ;
    System.out.println("Create how many form");
    num = sc.nextInt();
    String Name[]  = new String [num];
    int age[] = new int[num];
    for(int i=0;i<num;i++){
        System.out.print("Enter the " + i+1 + " name");
        Name[i] = sc.nextLine();
        System.out.println("Enter the " + i+1 + " age ");
        age[i] = sc.nextInt();
        }

     for(String N: Name ){
         System.out.println(N);  
      }
      for(int a:age ){
         System.out.println(a);  
      }
 }
}
    