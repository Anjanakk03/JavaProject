  //Nested if statement


package controlStatements;

public class NestedIfStatement4 
{
	public static void main(String[] args) 
	{
		int age=20,weight=59;
		  
		   if(age>=18)
		   {
			   if(weight>=50)
			   {
				   System.out.println("Eligible for blood donation");
				   
			   }  
			   else
			   {
				   System.out.println("Under weight , not eligible");
				   
			   }
	        }
		   else
		   {
			   System.out.println("Not eligible for Blood donation");
		   }

	}

}
