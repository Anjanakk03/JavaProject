package methods;
public class ConstructorTask 
{
    String accNo;
    String AcHName;
    int balance;
    
    
    public ConstructorTask(String accNo,String AcHName,int balance)
    {
    	this.accNo=accNo;
    	this.AcHName=AcHName;
    	this.balance=balance;
    }    
    public void display()
    {   
    	System.out.println("Account number :" + accNo);
    	System.out.println("Account holder Name :"+ AcHName);
    	System.out.println("Balance :"+ balance);
    	System.out.println();
    }
	public static void main(String[] args) 
	{
		System.out.println("Different Account Details");
		System.out.println("--------------------------");
		ConstructorTask  ob=new ConstructorTask ("CNRB004567","Anu",2000);
		ob.display();		
		ConstructorTask  ob1=new ConstructorTask ("CNRB004670","Ann",3000);
		ob1.display();
		ConstructorTask  ob2=new ConstructorTask ("CNRB003939","Anju",4000);
		ob2.display();
		ConstructorTask  ob3=new ConstructorTask ("CNRB004567","Aswin",2500);
		ob3.display();
	}
}
