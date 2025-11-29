
//method with return type and with argument

package methods;
public class ReturntypeAndArgument {

	public static void main(String[] args) 
	{
		ReturntypeAndArgument ob=new ReturntypeAndArgument();
		int subans=ob.sub(50,30);
		System.out.println("Result is " +subans);
	}
    public int sub(int a,int b)
    {
    	int c=a-b;
    	return c;
    }
}
