package basicpackage;

public class VariableTypes {
	
	int stId ; // instance variable
	static String companyName="Luminar";// static variable
	

	public static void main(String[] args) 
	{
		VariableTypes student1=new VariableTypes();
		VariableTypes student2=new VariableTypes();
	  
		student1.markDetails();
        System.out.println(student1.stId=100);
        System.out.println(student2.stId=101);
        System.out.println(VariableTypes.companyName);
	}
	
	public void markDetails()
	{
		int mark=120; // Local variable
		System.out.println("Marks =" +mark);
	}

}
