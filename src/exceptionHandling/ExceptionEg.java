package exceptionHandling;

public class ExceptionEg 
{
	public static void main(String[] args) 
	{	
		int [] n= {20,30,40};
    try 
    {
    	System.out.println(n[5]);
    }
    catch(Exception e2)
    {
    	System.out.println(e2.getMessage());
    }
    System.out.println("Successful");
	}
}
