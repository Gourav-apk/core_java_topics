import java.io.*;
class FileDemo1{
     public static void main(String [] args){
     File myfile = new File("C:\\Users\\GOURAV\\Documents\\OneNote Notebooks\\OneDrive\\Documents\\Desktop\\Shoping_trolley_components.xlsx");
     System.out.println("File name: " + myfile.getName());
     System.out.println("Path of file: " + myfile.getPath());
     System.out.println("Parent of file: " + myfile.getParent());
     
     System.out.println("File read: " + myfile.canRead());
     System.out.println("File write: " + myfile.canWrite());
     System.out.println("File excute: " + myfile.canExecute());
     System.out.println("File length: " + myfile.length());
     
     File f = new File("D:\\program\\Gourav_Kumar");
     if(f.mkdirs())
         System.out.println("created one within program");
     else
         System.out.println("sorry ....check the path");
    }
}