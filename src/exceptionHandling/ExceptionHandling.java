package exceptionHandling;
public class ExceptionHandling
{
	public static void main(String[] args) 
	{
		//Exception 1
	try
	{
	int	a=20,b=0;
    double d=a/b;
    System.out.println(d);
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());		
	}
	System.out.println("Hai");
	
	//Exception 2
	
	try
	{
		String s1=null;
		System.out.println((s1.length()));
	}
	catch(Exception ex)
	{
		System.out.println(ex.getMessage());
	}
	System.out.println("Hello");
	}
}
