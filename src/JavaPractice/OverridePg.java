package JavaPractice;

class Anim
{
  public void eat()
  {
	  System.out.println("Eatinggggg");
  }
}
class cat extends Anim
{
@Override
public void eat()
{
 System.out.println("Cat Eatinggggg");	
 super.eat();
}
}
public class OverridePg 
{
	public static void main(String[] args) 
	{
		cat ob=new cat();
		ob.eat();
	}

}
