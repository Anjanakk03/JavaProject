package oopsConcepts;
class Member
{
	String name;
	int age;
	String phNo;
	String address;
	int salary;	
	public void printDetails()
	{
		System.out.println("Name is " +name);
		System.out.println("Age is " +age);
		System.out.println("Phone number is " +phNo);
		System.out.println("Address is " +address);
		System.out.println("Salary is " +salary);
	}
}
class Employee extends Member
{
	String specialisation="MBA";
	
}
class Manager extends Member
{
	String dept="HR";
}
public class TaskInheritance 
{
	public static void main(String[] args) 
	{ 
		System.out.println("Employee details");
		System.out.println("-----------------");
		Employee e=new Employee();
		e.name="Anju";
		e.age=25;
		e.phNo="4568674856";
		e.address="jgdhhcrr";
		e.salary=35000;
		e.printDetails();
		System.out.println("Specialisation in " + e.specialisation);
		System.out.println();
		System.out.println("Manager details");
		System.out.println("-----------------");
		Manager m=new Manager();
		m.name="Anu";
		m.age=24;
		m.phNo="122361287";
		m.address="gdkjaxdf";
		m.salary=200000;
		m.printDetails();
		System.out.println("Department is " +m. dept);	
	}
}
