//method overloading

package oopsConcepts;

public class MethodOverloading 
{
    public void add()
    {
    	int a=10,b=20;
    	int c=a+b;
    	System.out.println(c);
    }
    public void add(int a,int b)
    {
    	
    	int c=a+b;
    	System.out.println(c);
    }
    public void add(double a,int b)
    {
    	double c=a+b;
    	System.out.println(c);
    }
    public void add(int a,int b,int c)
    {
    	int d=a+b+c;
    	System.out.println(d);
    }
    public void add(int a,double b)
    {
    	double c=a+b;
    	System.out.println(c);
    }
	public static void main(String[] args) 
	{
		MethodOverloading ob=new MethodOverloading();
		ob.add();
		ob.add(3.5, 10);
		ob.add(10, 20);
		ob.add(10, 2.4);
		ob.add(10, 20, 30);
	}

}
