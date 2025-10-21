import java.util.Scanner;
public class JaggedArray{
   public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
   int num [][]= new int [2][];
   int n;
   System.out.println("Please enter the column quantity");
   n = sc.nextInt();
   for(int i=0;i<n;i++){
     num[i] =new int[i];
    for(int j=0;j<num[i].length;j++)
       num[i][j] = sc.nextInt();
    }
  
  for(int i=0;i<2;i++){
     for(int j=0;j<num[i].length;j++){
        System.out.print(num[i][j] + "\n");
        }
   System.out.println(num[0][1]);
  }
 }
}     
  