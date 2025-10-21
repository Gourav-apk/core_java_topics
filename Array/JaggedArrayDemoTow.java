public class JaggedArrayDemoTow{
  public static void main(String [] args){
  int age [][] = new int[3][];
  age[0] = new int[3];
  age[1] = new int[5];
  age[2] = new int[7];
   
  for(int i=0;i<3;i++){
    for(int j=0;j<age[i].length;j++){
      age[i][j] = i*j;
     }
  }
 System.out.println("User input success");
 
 for(int i=0;i<3;i++){
    for(int j=0;j<age[i].length;j++){
      System.out.print(age[i][j] + "\t");
     }
    System.out.println("\n");
  }

  System.out.println(age[2][6]);
  }
}