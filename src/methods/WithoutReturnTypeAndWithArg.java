
//Without return type and with argument

package methods;
public class WithoutReturnTypeAndWithArg 
{
	public static void main(String[] args) 
	{
		WithoutReturnTypeAndWithArg ob=new WithoutReturnTypeAndWithArg();
		ob.div(100,5);		
	}
    public void div(double a,double b)
    {   
    	double c=a/b;
    	System.out.println(c);
    }
}
