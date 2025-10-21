import java.util.Scanner;
class MyException extends Exception {
       
     public String toString(){
      return "Roll Number should be of rang 1 to 75";
   }
      
 }

 class Student{
     int rollNo;
     String name;
     
     public Student(int rollno , String name) throws Exception{
              if((rollno <=0)||(rollno>75))
                throw new MyException();
              
               this.rollNo = rollno;
               this.name =name;
                  
     }
 public static void main(String [] args){
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter rollno and name");
    
          int rn = sc.nextInt();
          String name = sc.nextLine();
        try{
                  new Student(rn , name);
         }
       catch(MyException e){
           System.out.println(e);
          }
         System.out.println("One object is created");
     }
}