package methods;
public class BankDetailsTask 
{
    int Balance; 
	public static void main(String[] args) 
	{
	  BankDetailsTask ob=new BankDetailsTask();  
	  System.out.println("Account Details ");
	  System.out.println("----------------");
	  ob.display();
	  int b=ob.Balance=20000;
	  System.out.println("Balance is " +b);
	  ob.deposit(2500,20000);
	  ob.withdraw(1000,20000);	
	}
   public void display()
   {
	   String B_name="Canara Bank";
	   String AcH_Name="Anjana";
	   String Ac_number="CNRB0012334";
	   String Branch_name="Kannur";
	   System.out.println("Bank name : " +B_name);
	   System.out.println("Account holder Name : " +AcH_Name);
	   System.out.println("Account number : " +Ac_number);
	   System.out.println("Branch name : " +Branch_name);	 
   }
   public void deposit(double deposit,double d_balance)
   {
	   double d=Balance+deposit;   
	   System.out.println("Deposited amount id " +deposit);
	   System.out.println("Balance after deposit is "+d);
   }
   public void withdraw(double withdrawval,double w_balance)  
   {
	   double w=Balance-withdrawval;
	   System.out.println("Withdrawed amount is " + withdrawval);
	   System.out.println("Total balance after withdrawal is " +w);
   }
}
