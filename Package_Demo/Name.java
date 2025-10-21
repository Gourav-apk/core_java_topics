package CustomeName;

class Name{
  public String name;
  public void output(){
  name = "Gourav kumar";
    System.out.println("Your name is: " + name);
  }

  public static void main(String [] args){
  Name obj = new Name();
  obj.output();
 }
}