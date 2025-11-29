
//Method overriding

package oopsConcepts;
class Phone
{
	  public void call()
	   {
		   System.out.println("calling");
	   }
	}
class Samsung extends Phone
{
	@Override
	public void call()
	{
	
		System.out.println("samsung call");
		super.call();
	}
}
public class MethodOverriding {
	public static void main(String[] args)
	{
		Samsung s=new Samsung();
		s.call();
	}

}
