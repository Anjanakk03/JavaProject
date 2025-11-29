package methods;

public class MethodsTypeEg 
{
	public static void main(String[] args) 
	{
	MethodsTypeEg ob=new MethodsTypeEg();
	ob.getNum();
	ob.getName("Anjana"); 
	double m=ob.getMod();
	System.out.println("Modulus is " +m);
	String s2=ob.getwel("Hello ", " Welcome");
	System.out.println(s2);
	
	}
    public void getNum()
    {
    	int n=10;
    	System.out.println("Number is " +n);
    }
    public void getName(String s)
    {
    	System.out.println("Name is "+s);
    }
    public double getMod()
    {
    	double a=10,b=3;
    	double d=a%b;
    	return d;
    }
   public String getwel(String s,String s1)
   {
	   String r=s.concat(s1);
	   return r;
   }
}
