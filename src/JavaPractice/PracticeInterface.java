package JavaPractice;
interface Shape
{
	public void area1();
}
class circle implements Shape
{

	@Override
	public void area1()
	{
	double r=5;
	double A=3.14*(r*r);
	System.out.println("Area of circle is :"+ A);
	}
	
}
public class PracticeInterface {

	public static void main(String[] args) 
	{
		Shape ob=new circle();
		ob.area1();
	}

}
