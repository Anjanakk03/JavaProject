package controlStatements;

public class WhileLoopTask {

	public static void main(String[] args) {
		int num=34456;
		int c=0;
		while(num>0)
		{
			num=num/10;
			c++;
			
		}
		System.out.println("number of digit in the entered number = "+ c);
	}

}
