

	// Scanner class with String

package scannerClass;
import java.util.Scanner;
public class ScannerStringPg 
{  
	public static void main(String[] args) 
	{
			Scanner obj=new Scanner(System.in);
	        System.out.println("Enter Firstname : ");
	        String Firstname=obj.next();
	        System.out.println("Enter Lastname : ");
	        String Lastname=obj.next();
	        String Fullname=Firstname+" "+Lastname;  // name1+ " "+name2 for space between two names when combining it
	        System.out.println(Fullname);
	        
	        // for printing any character from a word
	        
	        
	        System.out.println("Enter a string : ");
	        char c1=obj.next().charAt(0);
	        System.out.println(c1);
		}

}



