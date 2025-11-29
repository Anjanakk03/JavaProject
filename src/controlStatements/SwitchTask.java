package controlStatements;

public class SwitchTask {

	public static void main(String[] args) {
		int a=10,b=5;
		
		int exp=1;  //also we can use char c='+'; and case value as operators
		
		System.out.println("Basic Calculator Operations");
		System.out.println("---------------------------");
		switch(exp)
		{
		case 1:
			
			System.out.println("(a+b) = "+(a+b)); 
		break;
		case 2:
			System.out.println("(a-b) = "+(a-b));
		break;
		case 3:
			System.out.println("(a*b) = "+(a*b));
		break;
		case 4:
			System.out.println("(a/b) = "+(a/b));
		break;
		
		case 5:
			System.out.println("(a%b) = "+(a%b));
		break;
		default:
			System.out.println("Invalid Choice");
		
		}
	}

}
