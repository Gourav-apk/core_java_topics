import Access.*;

class AccessModifiersInPackage extends AccessModifiers{
      public static void mainI(String [] args){
         AccessModifiersInPackage obj = new AccessModifiersInPackage();
        // obj.name ="Gourav kumar";
        // obj.age = 33;
         obj.phone = "969789436";
         obj.Address ="Karanpur hardwar";
        
         System.out.println("Your phone number is: " + obj.phone);
         System.out.println("Your address is: " + obj.Address);
    }
}