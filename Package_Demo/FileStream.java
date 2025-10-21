package UserFileStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileStream{
 public void FileSEAccess(){
   try{
     File file = new File("second.txt");
     Scanner sc = new Scanner(file);

     while(sc.hasNextLine()){
       String line =sc.nextLine();
        System.out.println("File se pada : " + line);
       }
      sc.close();
   }
  catch(FileNotFoundException e){
     System.out.println("File nahi mili!");
   }
 }
}