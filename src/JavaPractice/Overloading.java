package JavaPractice;
class Operation
{
public void sub()	
{ int a=10,b=2;
  int d=a-b;	
  System.out.println(d);
}

  public void sub(int a,int b)
  {
	  int dif=a-b;
	  System.out.println(dif);
  }
}
public class Overloading 
{
	public static void main(String[] args) 
	{
      Operation ob=new Operation();
      ob.sub();
      ob.sub(10,5);
  	}
}
