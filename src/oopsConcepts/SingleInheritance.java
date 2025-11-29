//Single inheritance

package oopsConcepts;
class Parent
{
	int a;
	public void parentMethod()
	{
	System.out.println("Parent Class Details");
	}
}
class Child extends Parent
{
 public void childMethod()
 {
	 int b=10;
	 System.out.println("b is "+b +" , it is a Child class details");
 }
}
public class SingleInheritance 
{
	public static void main(String[] args) 
	{
     Child ob=new Child();
     ob.childMethod();
     ob.parentMethod();
	}
}
