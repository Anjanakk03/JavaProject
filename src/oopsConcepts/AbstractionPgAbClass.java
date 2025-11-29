
//Abstraction achieved using abstract class

package oopsConcepts;
abstract class Car
{
   public void speed()
    {
     System.out.println("Car speed");	
    }
   abstract public void mileage();
   abstract public void acceleration();
}
class Kia extends Car
{
	@Override
	public void mileage() 
	{
		System.out.println("Kia mileage");
	}
	@Override
	public void acceleration() 
	{
	System.out.println("Kia acceleration");	
	}
}
class Lancer extends Car
{
	@Override
	public void mileage() 
	{
		System.out.println("Lancer mileage");
	}
	@Override
	public void acceleration() 
	{
		System.out.println("Lancer acceleration");
	}
	
}
public class AbstractionPgAbClass 
{
	public static void main(String[] args) 
	{
     Kia ob=new Kia();
     ob.acceleration();
     ob.speed();
     ob.mileage();
     Car l=new Lancer(); //reference object foe abstract class car ,cannot create object for car
     l.acceleration();
     l.speed();
     l.mileage();
	}
}
