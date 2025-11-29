package JavaPractice;
class Member1
{
	String name="Anu";
	int age=26;
	String mob="3567829997";
	String add="Kerala";
	int salary=23000;
public void display() 
{
System.out.println("Name : "+name);	
System.out.println("Age : "+age);
System.out.println("Phone number :" +mob);
System.out.println("Address:"+add);
System.out.println("Salary :"+salary);
}
}

class Emp extends Member1
{
  String sp="AI";
}
class Man1 extends Member1
{
 String dpt="HR";	
}
public class PracticeTask 
{
	public static void main(String[] args) 
	{
		Emp e1=new Emp();
		e1.display();
		System.out.println("Specialization :"+e1.sp);
		Man1 m1=new Man1();
		m1.display();
		System.out.println("Department :"+m1.dpt);
	}

}
