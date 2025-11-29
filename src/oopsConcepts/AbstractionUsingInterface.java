package oopsConcepts;
interface Bike
{
 public void speed();
 public void BAcceleration();
}
interface Motorbike extends Bike
{
	
}
class Splendor implements Motorbike
{

	@Override
	public void speed() 
	{
	System.out.println("Bike speed");	
	}

	@Override
	public void BAcceleration() 
	{
	System.out.println("Bike acceleration");	
	}
}
public class AbstractionUsingInterface 
{
	public static void main(String[] args) 
	{
		Motorbike s=new Splendor();
		s.BAcceleration();
		s.speed();
	}

}
