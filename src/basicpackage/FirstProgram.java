package basicpackage;

public class FirstProgram 
{ 
  public static void main(String[] args)
   {
     System.out.println("Anjana");
     System.out.println("July batch"); // Print  with line space
     System.out.println("Kannur"); //print in the same line
     System.out.println("Msc Cs");
     
     FirstProgram obj1=new FirstProgram();  // object creation
     obj1.add(); // calling
   }
  public void add()
  {
	  
	 int a=10,b=20;
	 int c;
	 c=a+b;
	 System.out.println(c);
  }
  
}
