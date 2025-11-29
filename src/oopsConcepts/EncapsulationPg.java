package oopsConcepts;
class Student12
{
	private int stId;
	private String Name;
	public int getStId()
	{
		return stId;
	}
	public void setStId(int stId) 
	{
		this.stId = stId;
	}
	public String getName() 
	{
		return Name;
	}
	public void setName(String name) 
	{
		Name = name;
	}
}
public class EncapsulationPg 
{
	public static void main(String[] args)
	{
	Student12 ob= new Student12();
	ob.setStId(101);
	ob.setName("Anu");
	System.out.println("Student Id :" +ob.getStId());
	System.out.println("Student Name : "+ob.getName());
	}
}
