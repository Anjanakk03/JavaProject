package oopsConcepts;
class Person 

{
	String name="Anju";
	int age=23;
	
}
class Student1 extends Person
{
int St_id;
public void display()
{   System.out.println("Student Details");
    System.out.println("---------------");
	System.out.println("Name is :" + name);
	System.out.println("Age is :" +age);

}
}
public class Task1 
{
	public static void main(String[] args) 
	{
		Student1 ob=new Student1();
		ob.display();
		System.out.println("Student id is :" + ob.St_id);
	}

}
