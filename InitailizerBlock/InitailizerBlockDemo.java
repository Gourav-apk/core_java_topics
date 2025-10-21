public class InitailizerBlockDemo{
 public static int age;
 public static String name;
 public int id;
 public String address;
 public String phone;
 public String FatherName;

 static{
    System.out.println("..........Static initailizer block start.............");
     age =10;
     name ="Gourav kumar";
     System.out.println(age);
     System.out.println(name);
     System.out.println("...............Static initailizer block end.............");
  }

  {
     System.out.println("................Initailizer block start...............");
      id=101;
      address="Karanpur Haridwar uttrakhand";
      System.out.println(id);
      System.out.println(address);
      System.out.println("..............Initializer block end.................");
  }

  InitailizerBlockDemo(){
   System.out.println("........default constructor start..........");
    phone ="9690789436";
    FatherName ="Kala Ram";
    System.out.println(phone);
    System.out.println(FatherName);
    System.out.println(".........default constructor end............");
   }

  public static void main(String [] args){
  System.out.println("Hi .. i am main method ");
  InitailizerBlock obj = new InitailizerBlock();
  System.out.println("main method is destroy");
  }

}

   