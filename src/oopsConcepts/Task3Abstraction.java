package oopsConcepts;
import java.util.Scanner;
interface Bank
{
public void acDetails();
public void balance();
public void deposit();
public void withdraw();
}
class Federal implements Bank
{
	int balance=20000;
	Scanner sc=new Scanner(System.in); 
	@Override
	public void acDetails()
	{   System.out.println("Enter the account number : ");
		String a=sc.next();
		System.out.println("Enter the Account holder name : ");
		String name=sc.next();
		System.out.println("Account number :"+ a);
		System.out.println("Account holder name : "+ name);
	}
	@Override
	public void balance()
	{
		System.out.println("Current balance is :" + balance);
	}
	@Override
	public void deposit() 
	{   
		System.out.println("Enter the deposit amount : ");
		int deposits=sc.nextInt();
		balance=balance+deposits;
		System.out.println("Balance after deposit is : "+ balance);
	}
	@Override
	public void withdraw() 
	{
		System.out.println("Enter the withdraw amount : ");
		
		int withdraw=sc.nextInt();
		balance=balance+withdraw;
		System.out.println("Balance after withdrawal is :"+balance);
	}
}
public class Task3Abstraction
{
	public static void main(String[] args) 
	{
		Federal f=new Federal();
		f.acDetails();
		f.balance();
		f.deposit();
		f.withdraw();
	}
}
