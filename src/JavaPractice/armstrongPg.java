package JavaPractice;

public class armstrongPg 
{

	public static void main(String[] args) 
	{
		int num=18;
		int temp=num;
		int sum=0;
		while(num>0)
		{
			int rem=num%10;
			int cube=rem*rem*rem;
			sum=sum+cube;
			num=num/10;
		}
		if(sum==temp)
		{
			System.out.println("Armstrong number ");
		}
		else
		{
			System.out.println(" not a armstrong number");
		}
	}

}
