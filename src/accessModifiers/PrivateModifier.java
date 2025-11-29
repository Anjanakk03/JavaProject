package accessModifiers;
class Animal
{ 
	private int  num=10;
	public void add()
	{
	
	System.out.println("Num "+ num);
	}
	
}
public class PrivateModifier 
{
	public static void main(String[] args)
	{
		
		Animal a=new Animal();
        a.add();
	}
}
