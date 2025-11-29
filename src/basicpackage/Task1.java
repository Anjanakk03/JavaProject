package basicpackage;

public class Task1 {

	public static void main(String[] args) {
		int a=45,b=23;
		System.out.println("a==b is"+(a==b));
	
//1.swap two numbers with a variable
		int c=20,d=30;
		
		System.out.println("before swap");
		System.out.println(c);
		System.out.println(d);
		int temp=c;
		c=d;
	    d=temp;
	    System.out.println("after swap");
	    
	    System.out.println(c);
		System.out.println(d);
		
//2. swap with out any variable
		
		c=c+d;
		c=c-d;
		System.out.println("c ="+c);
		
		System.out.println("d = "+d);
			
//3.Print the second digit in below number
	   int g=17;
	   
	   int rem=g%10;
	   System.out.println("Second digit of 17 is "+rem);
	}

}
