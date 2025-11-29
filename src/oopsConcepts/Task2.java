package oopsConcepts;
class Shape
{
	public void area()
	{
		System.out.println("Area");
	}
}
class Rectangle extends Shape
{
	@Override
 	public void area()
 	{
 		int l=10,b=5;
 		int r=l*b;
 		System.out.println("Area of rectangle  is :"+ r);
 		super.area();
 	}
}
class Circle extends Shape
{
	@Override
	public void area() 
	{
		double r=5,p=3.14;
		double a=r*r*p;
		System.out.println("Area of circle is : "+ a);
		super.area();
	}
}
public class Task2 
{
	public static void main(String[] args)
	{
		Rectangle r=new Rectangle();
		r.area();
		Circle c=new Circle();
		c.area();
	}
}
