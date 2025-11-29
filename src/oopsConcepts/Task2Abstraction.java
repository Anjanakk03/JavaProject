package oopsConcepts;
interface TvRemote
{
	public void Channelmoves();
}
interface SmartTvRemote extends TvRemote
{
	public void Google();
	
}
class TV implements SmartTvRemote
{
	@Override
	public void Channelmoves()
	{
		System.out.println("channel moves up and down");
		
	}

	@Override
	public void Google() 
	{
		System.out.println("google");
	}
}
public class Task2Abstraction 
{
	public static void main(String[] args) 
	{
		TV t=new TV();
		t.Channelmoves();
		t.Google();
	}

}
