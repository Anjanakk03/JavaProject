package methods;
public class ConstructorPg 
{
	  int stId;
	  String stName;
    public ConstructorPg(int stId,String stName)
	  {  
       this.stId=stId;
       this.stName=stName;
      }
	  public void display()
	  {
		  System.out.println(stId);
		  System.out.println(stName); 
	  }
	public static void main(String[] args) 
	{
		ConstructorPg ob=new ConstructorPg(101,"Ved");
		ob.display();//also print the statements using display method 
		ConstructorPg ob1=new ConstructorPg(102,"Ann");
		System.out.println(ob1.stId); //print statement
		System.out.println(ob1.stName);
	}
  
}
