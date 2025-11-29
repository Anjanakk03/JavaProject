package oopsConcepts;
class Animals
{
public void AnimMethod()
{
 System.out.println("Animal ");
}
}
class Cat extends Animals
{
public void catMethod()
{
System.out.println("Cat");
}
}
class Dog extends Animals
{
public void dogMethod()
{
	System.out.println("dog");
}
}
public class HierarchicalInheritance 
{
	public static void main(String[] args) 
	{
     Cat c=new Cat(); //create objects for child class methods
     Dog d=new Dog();
     c.catMethod();
     c.AnimMethod();
     d.dogMethod();
     d.AnimMethod();
	}

}
