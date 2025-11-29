package basicpackage;

public class Operators 
{
    
	public static void main(String[] args) 
	 {
     int a=20,b=10;
	 System.out.println("----- Arithmetic operators-------  ");
   
     System.out.println("a+b =" +(a+b));
     System.out.println("a-b ="+(a-b));
     System.out.println("a/b ="+(a/b)); // Quotient
     System.out.println("a%b ="+(a%b));  //Remainder
     
     System.out.println("------Assignment operators-------");
     
     int c=a;
     System.out.println("c=a the value is "+c);
     System.out.println("a+=b "+(a+=b)); // 20+10=30
     System.out.println("a-=b "+ (a-=b));//30-10=20
     
     System.out.println("-------Relational operators--------");
     
     System.out.println("a==b  "+ (a==b));
     System.out.println("a>=b "+ (a>=b));
     System.out.println("a<=b "+(a<=b));
     System.out.println("a!=b "+(a!=b));
     
     System.out.println("-------Logical operatprs-----");
    
	 String un="abc";
	 String pw="abc123";
	 System.out.println((un=="abc")&&(pw=="abc123"));
	 System.out.println((un=="abch")&&(pw=="abc123"));
	 System.out.println(!(un=="abc"));
	 
	 System.out.println("----Unary operators-----");
	 
	 int num=10;
	 System.out.println("Unary plus");
	 //unary plus  ++  increment by 1
	 System.out.println(num++);
	 System.out.println(num);
	 System.out.println(++num);

	 System.out.println("unary minus");
	 // unary minus   -- decrement by 1
	 System.out.println(num--);
	 System.out.println(num);
	 System.out.println(--num);
	
	 }

     
}
