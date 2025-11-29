
//Method with out return type and with out argument

package methods;
public class NoReturntypeNoArguments
{
	public static void main(String[] args) 
	{
		NoReturntypeNoArguments ob=new NoReturntypeNoArguments();
		ob.add();
	}
     public void add()
     {
	   int a=10,b=20;
	   int c=a+b;
	   System.out.println("Sum is " +c);
      }
}
