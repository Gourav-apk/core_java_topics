class roomTwo{
   private int age;
   private String name;
   private int roomNo;
   
  public roomTwo(int age , String name , int roomNo){
     this.age= age;
     this.name=name;
     this.roomNo =roomNo;
   }

   public void show(){
    System.out.println("Name: " +  name);
    System.out.println("Age: " + age);
    System.out.println("Room No: " + roomNo);
    Home obj = new Home();
    System.out.println("Address: " + obj.address);
  }
}

class Home{
   public String address = "Karanpur haridwar uttrakhand";
   public static void main(String [] name){
   roomTwo obj = new roomTwo(21 , "Gourav kumar" , 1012);
   obj.show();
 }
}

