class EqualMethodDemo{
   public void show(){
    }

   public static void main(String []args){
   EqualMethod s1 = new EqualMethod();
   EqualMethod s2 = new EqualMethod();
   

   if(s1==s2)
     System.out.println("Both are equals");
   else
     System.out.println("Both are different");
  }
}