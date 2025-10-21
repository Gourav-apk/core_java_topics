class Student{
  protected int rollno;
  protected String name;
   
 public Student(int rollno, String name){
  this.rollno = rollno;
  this.name = name;
 }

 public String toString(){
  return "Roll no: " + rollno + "  Name: " + name;
 }
 
 public int hashCode(){
  return rollno;
 }


public static void main(String [] args){
  Student s1  = new Student(44,"Gourav kumar");
  System.out.println(s1);
  System.out.println(Integer.toHexString(s1.hashCode());
  System.out.println("HashCode: " + s1.hashCode());
 
 }
}
