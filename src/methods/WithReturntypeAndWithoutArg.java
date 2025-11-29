
// with return type without argument

package methods;
public class WithReturntypeAndWithoutArg 
{
	public static void main(String[] args) 
	{
		WithReturntypeAndWithoutArg ob= new WithReturntypeAndWithoutArg();
		int r=ob.mul();
		System.out.println(r);

	}
public int mul()
{
	int a=10,b=5;
	int c=a*b;
	return c;
}
}
