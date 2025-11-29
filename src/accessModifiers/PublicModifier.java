package accessModifiers;

class Fruits
{
	public void shows()
	{
		System.out.println("Public method");
	}
	
}
public class PublicModifier{

	public static void main(String[] args) {
		Fruits ob= new Fruits();
		ob.shows();
	}

}
