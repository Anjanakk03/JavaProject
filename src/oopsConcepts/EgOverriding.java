package oopsConcepts;
class Animals1
{
public void speak()
{
System.out.println("Speak");
}
}
class Dogs extends Animals1
{
	@Override
	public void speak() 
	{
	    System.out.println("Dog Barks");
		super.speak();
	}
}
public class EgOverriding 
{
	public static void main(String[] args) 
	{
		Dogs d=new Dogs();
		d.speak();
	}
}
