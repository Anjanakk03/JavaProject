package JavaPractice;

class Parent1
{ 
	
	String name="Hanna";	
	int Age=23;
	
}
class stud extends Parent1
{
int stId=02;
public void display1()
{
	System.out.println("Name: "+name);
	System.out.println("Age :"+Age);
	System.out.println("StudId :"+stId);
}
}
public class PracticeStud 
{
	public static void main(String[] args) 
	{
		stud s=new stud();
		s.display1();
	}

}
