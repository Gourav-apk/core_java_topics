class CommandLineInput{
   public static void main(String [] args){
    String name =args[0];
    int age =Integer.parseInt(args[1]);
    System.out.println("Hello " + name + ", Your age is " + age);
  }
}