class WithException{
    int age[] = new int[5];

    public void set(){
      for(int i=0;i<5;i++){
          age[i] =21+i;
       }
     }
    
    public void get(){
      for(int i=0;i<=5;i++){
        System.out.println(age[i]);
      }
    }

    public static void main(String [] args){

     ExceptionDemo obj = new ExceptionDemo();
     obj.set();
    try{
     obj.get();
     }
    catch(Exception e){
      System.out.println("Exception generated: " + e);
     }

    System.out.println("After try catch block");

   }
}

        
        
       