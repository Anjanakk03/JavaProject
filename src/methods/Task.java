
//Area of square,triangle,rectangle and circle

package methods;
public class Task {

	public static void main(String[] args)
{

      Task ob=new Task();
      ob.square();
      int Area=ob.rectangle(10,5);
      System.out.println("Area of rectangle is"+Area);
      double n=ob.triangle();
      System.out.println("Area of triangle is "+n);
      ob.circles(5);
	}
	public void square()
	{
		int a=10;	
		int s=a*a;
		System.out.println("Area of square is " +s);
	}
	public int rectangle(int l,int b)
	{
		int r=l*b;
		return r;
	}
	
  public double triangle()
    {
    double b=10,h=2,m=0.5;
   	double s=b*h;
    double f=m*s;
    return f;
    }
  public void circles(double d)
    {
    	double n=d*d;
    	double a=3.14*n;
    	System.out.println("Area of circle is " +a);
    }
}
