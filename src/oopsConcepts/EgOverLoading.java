package oopsConcepts;
class Books
{
public void rate()
{
System.out.println();	
}
}
class novel
{
	public void rate(int price)
	{		
		System.out.println("Novel price is :"+ price);
	}
}
public class EgOverLoading 
{
	public static void main(String[] args) 
	{
		novel n=new novel();
		n.rate(200);
	}
}
